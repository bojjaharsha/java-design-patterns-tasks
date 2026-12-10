package task1;

import java.util.UUID;

public class Session {
    private final String sessionId;
    private final User user;

    public Session(User user) {
        this.sessionId = UUID.randomUUID().toString();
        this.user = user;
    }

    public String getSessionId() {
        return sessionId;
    }

    public User getUser() {
        return user;
    }
}