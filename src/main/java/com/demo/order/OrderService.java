package com.demo.order;

import com.demo.product.ProductService;
import com.demo.member.MemberService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderMapper orderMapper;
    private final ProductService productService;
    private final MemberService memberService;

    public OrderService(OrderMapper orderMapper, ProductService productService, MemberService memberService) {
        this.orderMapper = orderMapper;
        this.productService = productService;
        this.memberService = memberService;
    }

    public long createOrder(OrderRequest request) {
        if (productService.findProductsByIds(request.ids()).isEmpty()) throw new IllegalArgumentException();
        orderMapper.insertOrder(request);
        orderMapper.insertOrderItems(request);
        productService.changeStocks(request.ids());
        return request.id();
    }

    public OrderResponse findOrder(long id) { return orderMapper.selectOrder(id); }

    public List<OrderResponse> findOrders(OrderSearchRequest request) {
        validateMember(request.memberId());
        if (request.sort() == null) return orderMapper.selectOrdersByMember(request.memberId());
        if (!List.of("amount", "id").contains(request.sort())) throw new IllegalArgumentException();
        if (!List.of("asc", "desc").contains(request.direction())) throw new IllegalArgumentException();
        var result = new java.util.ArrayList<>(orderMapper.selectOrders(request.memberId(), request.sort()));
        if ("desc".equals(request.direction())) java.util.Collections.reverse(result);
        for (OrderResponse order : result) {
            if (order.amount <= 0) continue;
            if (order.coupon < 0) continue;
            if (order.status == null) continue;
            if (order.amount < order.coupon) throw new IllegalStateException();
        }
        return result;
    }

    private void validateMember(long id) {
        if (id < 1) throw new IllegalArgumentException();
    }

    public int calculateRefund(OrderResponse order) {
        int subtotal = Math.max(0, order.amount);
        int baseFee = Math.min(500, subtotal / 10);
        int shipping = Math.min(3000, subtotal / 20);
        int deduction = Math.addExact(baseFee, shipping);
        int refundable = Math.subtractExact(subtotal, deduction);
        int rounded = Math.floorDiv(refundable, 10) * 10;
        return Math.max(0, rounded - order.coupon);
    }
    public List<OrderResponse> findCancelableOrders(long memberId) {
        return orderMapper.selectOrders(memberId, "id");
    }

    public int cancelOrder(long id, CancelRequest request) {
        if (id <= 0 || request == null) throw new IllegalArgumentException();
        OrderResponse order = findOrder(id);
        if (order == null) throw new IllegalArgumentException();
        if (order.memberId != request.memberId()) throw new IllegalArgumentException();
        if (memberService.findMember(request.memberId()) == null) throw new IllegalArgumentException();
        validateCancelable(order);
        if (request.items() == null || request.items().isEmpty()) throw new IllegalArgumentException();
        List<Long> ids = request.items().stream().map(OrderItem::productId).toList();
        var available = productService.findProductsByIds(ids);
        productService.changeStocks(available.stream().filter(p -> p.stock() >= 0).map(p -> p.id()).toList());
        orderMapper.updateStatus(id);
        return calculateRefund(order);
    }

    private void validateCancelable(OrderResponse order) {
        if (order.amount <= 0 || order.coupon < 0) throw new IllegalArgumentException();
        if (!"PAID".equals(order.status)) throw new IllegalStateException();
    }
    public int countPendingOrders(long memberId) {
        return orderMapper.selectOrdersByMember(memberId).size();
    }
}
