import java.util.ArrayList;
import java.util.List;

public class LoggerFactory {

    private static final List<Destination> destinations = new ArrayList<>();

    public static Logger getLogger(Class<?> clazz) {
        return new Logger(clazz.getSimpleName(), destinations);
    }

    public static void addDestination(Destination destination) {
        destinations.add(destination);
    }
}
