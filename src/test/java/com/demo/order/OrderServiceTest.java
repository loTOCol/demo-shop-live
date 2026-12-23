package com.demo.order;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {
    @Test void refundDeductsCoupon() {
        OrderResponse order = new OrderResponse();
        order.amount = 10000;
        order.coupon = 1000;
        assertEquals(8000, new OrderService(null, null, null).calculateRefund(order));
    }
    @Test void rejectsUnknownSortField() {
        var service = new OrderService(null, null, null);
        var request = new OrderSearchRequest(1, "unknown", "asc");
        assertThrows(IllegalArgumentException.class, () -> service.findOrders(request));
    }
}
