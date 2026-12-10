package task1;

public class InsufficientRightsException extends RuntimeException {
    private final User user;
    private final String accessedPath;

    public InsufficientRightsException(User user, String accessedPath) {
        super("User '" + user + "' does not have permission to access: " + accessedPath);
        this.user = user;
        this.accessedPath = accessedPath;
    }

    public User getUser() {
        return user;
    }

    public String getAccessedPath() {
        return accessedPath;
    }
}