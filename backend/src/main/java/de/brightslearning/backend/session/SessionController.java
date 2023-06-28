package de.brightslearning.backend.session;

import de.brightslearning.backend.user.BnbUser;
import de.brightslearning.backend.user.BnbUserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Optional;

@RestController
public class SessionController {

    private BnbUserService userService;
    private SessionService sessionService;


    @Autowired
    public SessionController(BnbUserService userService, SessionService sessionService) {
        this.userService = userService;
        this.sessionService = sessionService;
    }

    @PostMapping("/api/users/login")
    public Session getUserByUsernameAndPassword(@RequestBody Login login, HttpServletResponse response) {

        BnbUser loggedinUser = this.userService.findUserByUsernameAndPassword(login.getUsername(), login.getPassword());

        if (loggedinUser != null) {
            Session session = new Session(loggedinUser, Instant.now().plusSeconds(7 * 24 * 60 * 60)); //expires one week from now
            sessionService.save(session);

            //store the session ID in a cookie to keep the username secret
            Cookie cookie = new Cookie("sessionId", session.getId());
            response.addCookie(cookie);

            // Login successful
            return session;
        }
        return null;
    }

    @PostMapping("/api/users/logout")
    public BnbUser logout(@CookieValue(value = "sessionId", defaultValue = "") String sessionId, HttpServletResponse response) {
        Optional<Session> optionalSession = sessionService.findByIdAndExpiresAt(sessionId, Instant.now());
        optionalSession.ifPresent(session -> sessionService.delete(session));

        Cookie cookie = new Cookie("sessionId", "");
        cookie.setMaxAge(0);
        response.addCookie(cookie);

        return null;
    }
}
