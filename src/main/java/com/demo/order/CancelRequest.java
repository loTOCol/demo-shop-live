package com.demo.order;

public record CancelRequest(long memberId, java.util.List<OrderItem> items) {}
