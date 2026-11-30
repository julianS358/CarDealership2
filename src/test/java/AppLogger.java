import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Centralized logging utility for the Car Dealership Management System.
 * Configures a shared {@link Logger} instance that writes log records to
 * {@code cardealerApp.log} in plain text format.
 */
public class AppLogger {
    private static final Logger LOGGER = Logger.getLogger("CarDealershipLogger");

    static {
        try {
            FileHandler fileHandler = new FileHandler("cardealerApp.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
            LOGGER.setLevel(Level.ALL);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to initialize file handler for cardealerApp.log", e);
        }
    }

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private AppLogger() {
    }

    /**
     * Returns the shared application logger configured to write to {@code cardealerApp.log}.
     *
     * @return the configured {@link Logger} instance
     */
    public static Logger getLogger() {
        return LOGGER;
    }
}