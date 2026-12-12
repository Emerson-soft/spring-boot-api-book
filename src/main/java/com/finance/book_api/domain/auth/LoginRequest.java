package com.finance.book_api.domain.auth;

public record LoginRequest(
    String email,
    String password
) {}
