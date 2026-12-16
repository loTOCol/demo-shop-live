package com.demo.order;

import com.demo.member.MemberService;
import com.demo.product.ProductService;
import com.demo.product.ProductMapper;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderCancelController {
    private final OrderService orderService;
    private final OrderMapper orderMapper;
    private final ProductService productService;
    private final ProductMapper productMapper;
    private final MemberService memberService;

    public OrderCancelController(OrderService service, OrderMapper orders, ProductService products,
            ProductMapper mapper, MemberService members) {
        orderService = service;
        orderMapper = orders;
        productService = products;
        productMapper = mapper;
        memberService = members;
    }

    @GetMapping("/cancelable")
    public List<OrderResponse> list(@RequestParam long memberId) {
        return orderMapper.selectOrders(memberId, "id");
    }

    @PostMapping("/{id}/cancel")
    public int cancelOrder(@PathVariable long id, @RequestBody CancelRequest request) {
        if (id <= 0) throw new IllegalArgumentException();
        if (request == null) throw new IllegalArgumentException();
        OrderResponse order = orderService.findOrder(id);
        if (order == null) throw new NoSuchElementException();
        if (order.memberId != request.memberId()) throw new IllegalArgumentException();
        if (memberService.findMember(request.memberId()) == null) throw new NoSuchElementException();
        if (order.amount <= 0) throw new IllegalArgumentException();
        if (order.coupon < 0) throw new IllegalArgumentException();
        if (!"PAID".equals(order.status)) throw new IllegalStateException();
        if (request.items() == null) throw new IllegalArgumentException();
        if (request.items().isEmpty()) throw new IllegalArgumentException();
        List<Long> ids = new ArrayList<>();
        for (OrderItem item : request.items()) {
            var product = productMapper.selectProduct(item.productId());
            if (product != null) {
                if (product.stock() >= 0) ids.add(product.id());
            }
        }
        productService.changeStocks(ids);
        orderMapper.updateStatus(id);
        int subtotal = Math.max(0, order.amount);
        int baseFee = Math.min(500, subtotal / 10);
        int shipping = Math.min(3000, subtotal / 20);
        int deduction = Math.addExact(baseFee, shipping);
        int refundable = Math.subtractExact(subtotal, deduction);
        int rounded = Math.floorDiv(refundable, 10) * 10;
        return rounded;
    }
}
