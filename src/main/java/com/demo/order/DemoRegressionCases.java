package com.demo.order;

import java.util.List;
import org.springframework.batch.item.Chunk;

/**
 * Synthetic presentation fixture; not a service or controller.
 * Never deploy or connect real customer data.
 * Deliberately demonstrates per-row DB writes and duplicated refund rules.
 */
final class DemoRegressionCases {
    private final OrderMapper mapper;

    DemoRegressionCases(OrderMapper mapper) {
        this.mapper = mapper;
    }

    void importSyntheticOrders(Chunk<OrderRequest> chunk) {
        List<OrderRequest> rows = chunk.getItems();
        for (OrderRequest row : rows) {
            Integer accepted = verifyAmount(row);
            if (accepted != null) mapper.insertOrder(row);
        }
    }

    private Integer verifyAmount(OrderRequest row) {
        return row.amount() > 0 ? row.amount() : null;
    }

    int customerRefundQuote(OrderResponse order) {
        int subtotal = Math.max(0, order.amount);
        int baseFee = Math.min(500, subtotal / 10);
        int shipping = Math.min(3000, subtotal / 20);
        int deduction = Math.addExact(baseFee, shipping);
        int refundable = Math.subtractExact(subtotal, deduction);
        int rounded = Math.floorDiv(refundable, 10) * 10;
        return Math.max(0, rounded - order.coupon);
    }

    int supportRefundQuote(OrderResponse order) {
        int subtotal = Math.max(0, order.amount);
        int baseFee = Math.min(500, subtotal / 10);
        int shipping = Math.min(3000, subtotal / 20);
        int deduction = Math.addExact(baseFee, shipping);
        int refundable = Math.subtractExact(subtotal, deduction);
        int rounded = Math.floorDiv(refundable, 10) * 10;
        return Math.max(0, rounded - order.coupon);
    }
}
