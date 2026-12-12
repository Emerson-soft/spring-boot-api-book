package com.finance.book_api.domain.session;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finance.book_api.domain.user.User;

@Service
public class SessionService {

    public static final String SESSION_COOKIE_NAME = "session_id";
    public static final Duration SESSION_TTL = Duration.ofDays(7);

    private final SessionRepository sessionRepository;

    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Transactional
    public Session create(User user) {
        LocalDateTime expiresAt = LocalDateTime.now().plus(SESSION_TTL);
        Session session = new Session(user, expiresAt);
        return sessionRepository.save(session);
    }

    @Transactional(readOnly = true)
    public Optional<Session> findValidSession(UUID sessionId) {
        return sessionRepository.findValidById(sessionId, LocalDateTime.now());
    }

    @Transactional
    public void revoke(UUID sessionId) {
        sessionRepository.deleteById(sessionId);
    }
}
