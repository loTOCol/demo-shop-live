package com.demo.order;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DemoDefiniteCasesTest {
    @Test
    void refundDeductsFixedAmount() {
        assertEquals(1500, new DemoDefiniteCases().refundAmount(2000));
    }

    @Test
    void refundNeverFallsBelowZero() {
        var cases = new DemoDefiniteCases();
        assertEquals(0, cases.refundAmount(500));
        assertEquals(0, cases.refundAmount(300));
        assertEquals(0, cases.refundAmount(0));
    }
}
