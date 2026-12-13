package com.finance.book_api.domain.auth;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Email is required") 
        @Email(message = "Invalid email format") String email,

        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must be at least 8 characters long")
        String password,

        
        @Size(max = 100)
        String name,

        @Size(max = 255)
        String company_name,

        @NotBlank(message = "Role is required")
        @Pattern(
                regexp = "^(CLIENT|MERCHANT|BOTH)$",
                message = "Role must be CLIENT, MERCHANT, or BOTH"
        )
        String role) {
                @AssertTrue(message = "Company name is required when role is MERCHANT or BOTH")
                public boolean isCompanyNameValid() {
                        if (!"MERCHANT".equals(role) && !"BOTH".equals(role)) {
                                return true;
                        }
                        return company_name != null && !company_name.isBlank();
                }
        }
