package com.demo.order;

import com.demo.member.*;
import com.demo.product.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderCancelControllerTest {
    @Test void cancellationRefundMatchesCouponOrder() {
        var orders = mock(OrderMapper.class);
        var members = mock(MemberService.class);
        var products = mock(ProductService.class);
        var mapper = mock(ProductMapper.class);
        var service = new OrderService(orders, products, members);
        var controller = new OrderCancelController(service, orders, products, mapper, members);
        var order = new OrderResponse();
        order.id = 42;
        order.memberId = 1;
        order.status = "PAID";
        order.amount = 10000;
        order.coupon = 1000;
        var product = new ProductResponse(2, "Test", 5, 10000);
        when(orders.selectOrder(42L)).thenReturn(order);
        when(members.findMember(1L)).thenReturn(new MemberResponse(1L, "demo"));
        when(mapper.selectProduct(2L)).thenReturn(product);
        when(products.findProductsByIds(List.of(2L))).thenReturn(List.of(product));
        int result = controller.cancelOrder(42L, new CancelRequest(1L, List.of(new OrderItem(2L))));
        assertEquals(8000, result);
    }
}
