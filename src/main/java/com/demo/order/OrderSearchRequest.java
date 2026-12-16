package com.demo.order;

public record OrderSearchRequest(long memberId, String sort, String direction) {}
