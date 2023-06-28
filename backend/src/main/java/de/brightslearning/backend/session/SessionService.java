package de.brightslearning.backend.session;

import lombok.Getter;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Getter
@Service
public class SessionService {
    private SessionDAO sessionDAO;

    public SessionService(SessionDAO sessionDAO) {
        this.sessionDAO = sessionDAO;
    }

    public Optional<Session> findByIdAndExpiresAt(String sessionId, Instant instant) {
        return this.sessionDAO.findByIdAndExpiresAtAfter(sessionId, instant);
    }

    public void save(Session session) {
        this.sessionDAO.save(session);
    }

    public void delete(Session session) {
        this.sessionDAO.delete(session);
    }
}