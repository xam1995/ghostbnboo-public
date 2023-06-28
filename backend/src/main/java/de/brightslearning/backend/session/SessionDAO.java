package de.brightslearning.backend.session;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;

public interface SessionDAO extends JpaRepository<Session, Integer> {
    Optional<Session> findByIdAndExpiresAtAfter(String id, Instant expiresAt);

}
