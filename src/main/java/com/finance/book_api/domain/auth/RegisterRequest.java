package com.finance.book_api.domain.auth;

public record RegisterRequest(
    String email,
    String password,
    String name,
    String companyName,
    String role
) {}
