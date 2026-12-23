package com.demo.order;

/** Synthetic presentation-only source fixture. Not deployed. Deliberate compile/runtime regressions. */
final class DemoDefiniteCases {
    // Identical primitive signatures are not overloads.
    int refundAmount(int subtotal) { return Math.max(0, subtotal - 500); }
    int refundAmount(int subtotal) { return Math.max(0, subtotal - 500); }

    // No base case: this call cannot return normally.
    private static int calculateRefund(int subtotal) { return calculateRefund(subtotal); }

    // The file stream is created but no reference is retained to close it.
    int readFirstByte(java.nio.file.Path path) throws java.io.IOException {
        return java.nio.file.Files.newInputStream(path).read();
    }
}