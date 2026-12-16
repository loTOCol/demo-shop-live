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
        if (request.memberId() < 1) throw new IllegalArgumentException();
        return orderMapper.selectOrdersByMember(request.memberId());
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
}
