import java.util.Objects;

public class AlertListenerFactory {

    public static AlertListener getListener(String listenerName) {
        if(Objects.equals(listenerName, "console")) {
            return new ConsoleLogAlertListener();
        }
        return null;
    }
}
