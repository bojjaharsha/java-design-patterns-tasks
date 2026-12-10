package task1;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.Set;

public class ServerConfig {
    private static volatile ServerConfig instance;
    private static String configFilePath = "config.properties";
    private static final Set<String> VALID_LEVELS = Set.of("ADMIN", "USER", "GUEST");

    private final Properties userLevels = new Properties();

    public static ServerConfig getInstance() {
        if (instance == null) {
            synchronized (ServerConfig.class) {
                if (instance == null) {
                    instance = new ServerConfig();
                }
            }
        }
        return instance;
    }

    private ServerConfig() {
        // load configuration from file
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(configFilePath)) {
            if (input == null) {
                throw new IllegalStateException("Config file not found: " + configFilePath);
            }
            userLevels.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config file: " + configFilePath, e);
        }

        // validate
        validate();
    }

    private void validate() {
        if (userLevels.isEmpty()) {
            throw new IllegalStateException("Config file is empty.");
        }
        for (String user : userLevels.stringPropertyNames()) {
            String level = userLevels.getProperty(user).trim().toUpperCase();
            if (!VALID_LEVELS.contains(level)) {
                throw new IllegalStateException("Invalid access level '" + level + "' for user: " + user);
            }
        }
    }

    public String getAccessLevel(User u) {
        if (u == null || u.getUsername() == null) {
            return "NONE";
        }
        return userLevels.getProperty(u.getUsername(), "NONE").trim().toUpperCase();
    }
}