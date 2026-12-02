package android.webkit;

public class ConsoleMessage {
    public String message() {
        return "";
    }

    public int lineNumber() {
        return 0;
    }

    public String sourceId() {
        return "";
    }

    public MessageLevel messageLevel() {
        return MessageLevel.LOG;
    }

    public enum MessageLevel {
        TIP, LOG, WARNING, ERROR, DEBUG
    }
}