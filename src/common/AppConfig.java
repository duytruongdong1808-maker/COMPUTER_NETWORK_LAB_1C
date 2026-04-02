package common;

public final class AppConfig {
    public static final String DEFAULT_CHAT_HOST = "localhost";
    public static final int DEFAULT_CHAT_PORT = 5000;

    public static final String DEFAULT_WEB_HOST = "example.com";
    public static final int DEFAULT_WEB_PORT = 80;
    public static final String DEFAULT_WEB_PATH = "/";
    public static final String DEFAULT_WEB_OUTPUT_FILE = "homepage.html";

    private AppConfig() {
        // Prevent creating utility class objects.
    }
}
