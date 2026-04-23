package exercise1;

public class Logger {
    private static Logger instance;

    private Logger() {
        // Khởi tạo private để ngăn việc tạo instance từ bên ngoài
    }

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[LOG]: " + message);
    }
}
