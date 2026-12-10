package task1;

import java.util.Map;

public class AccessChecker {
    private static volatile AccessChecker instance;

    private final ServerConfig config = ServerConfig.getInstance();
    private final Map<String, Integer> levelRanks;

    public static AccessChecker getInstance() {
        if (instance == null) {
            synchronized (AccessChecker.class) {
                if (instance == null) {
                    instance = new AccessChecker();
                }
            }
        }
        return instance;
    }

    private AccessChecker() {
        levelRanks = Map.of(
            "NONE", 0,
            "GUEST", 1,
            "USER", 2,
            "ADMIN", 3
        );
    }

    public boolean mayAccess(User user, String path) {
        if (user == null || path == null || path.isBlank()) {
            return false;
        }

        String userLevel = config.getAccessLevel(user);
        int userRank = levelRanks.getOrDefault(userLevel, 0);
        int requiredRank = getRequiredRank(path);

        return userRank >= requiredRank;
    }

    private int getRequiredRank(String path) {
        if (path.startsWith("/admin")) {
            return levelRanks.get("ADMIN");
        } else if (path.startsWith("/user")) {
            return levelRanks.get("USER");
        } else if (path.startsWith("/public")) {
            return levelRanks.get("GUEST");
        }
        return levelRanks.get("ADMIN");
    }
}