package enums;

public enum LogType {
    INFO, ERROR, WARNING, ATTACK;

    public String getIcon(){
        return switch (this) {
            case INFO -> "ℹ️";
            case ERROR -> "❌";
            case WARNING -> "⚠️";
            case ATTACK -> "⚔️";
        };
    }
}
