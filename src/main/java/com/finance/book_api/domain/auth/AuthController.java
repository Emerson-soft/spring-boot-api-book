package com.finance.book_api.domain.auth;

import java.time.Duration;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.book_api.domain.session.Session;
import com.finance.book_api.domain.session.SessionService;
import com.finance.book_api.domain.user.User;
import com.finance.book_api.domain.user.UserResponse;
import com.finance.book_api.infra.security.SessionAuthenticationFilter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final SessionService sessionService;

    public AuthController(AuthService authService, SessionService sessionService) {
        this.authService = authService;
        this.sessionService = sessionService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/sessions")
    public ResponseEntity<UserResponse> login(@RequestBody LoginRequest request) {
        Session session = authService.createSession(request);
        ResponseCookie cookie = buildSessionCookie(session.getId().toString(), SessionService.SESSION_TTL);

        return ResponseEntity.ok()
            .header(HttpHeaders.SET_COOKIE, cookie.toString())
            .body(UserResponse.from(session.getUser()));
    }

    @GetMapping("/me")
    public UserResponse me(@AuthenticationPrincipal User user) {
        return UserResponse.from(user);
    }

    @DeleteMapping("/sessions")
    public ResponseEntity<Void> logout(HttpServletRequest request) {
        SessionAuthenticationFilter.extractSessionId(request)
            .ifPresent(sessionService::revoke);

        ResponseCookie clearedCookie = buildSessionCookie("", Duration.ZERO);

        return ResponseEntity.noContent()
            .header(HttpHeaders.SET_COOKIE, clearedCookie.toString())
            .build();
    }

    private ResponseCookie buildSessionCookie(String value, Duration maxAge) {
        return ResponseCookie.from(SessionService.SESSION_COOKIE_NAME, value)
            .httpOnly(true)
            .secure(false) // set true in production (HTTPS)
            .path("/")
            .maxAge(maxAge)
            .sameSite("Lax")
            .build();
    }
}
