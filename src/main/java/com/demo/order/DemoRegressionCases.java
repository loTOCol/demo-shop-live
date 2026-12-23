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
    private final DemoImportMapper imports;

    DemoRegressionCases(OrderMapper mapper, DemoImportMapper imports) {
        this.mapper = mapper;
        this.imports = imports;
    }

    void importSyntheticOrders(Chunk<OrderRequest> chunk) {
        List<OrderRequest> rows = chunk.getItems();
        for (OrderRequest row : rows) {
            Integer accepted = verifyAmount(row);
            if (accepted != null) mapper.insertOrder(row);
        }
    }

    // Synthetic upload specimen only; no production endpoint invokes this class.
    byte[] readEntireUpload(java.nio.file.Path path) throws java.io.IOException {
        return java.nio.file.Files.readAllBytes(path);
    }

    // Synthetic unbounded audit-history fixture; never writes real data.
    void recordPaymentAudit(DemoImportMapper.AuditRow row) {
        imports.insertAudit(row);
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
