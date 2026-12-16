package com.demo.order;

public record OrderRequest(long id, long memberId, int amount, java.util.List<Long> ids) {}
