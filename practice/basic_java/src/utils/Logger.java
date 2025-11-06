package utils;

import enums.LogType;

public class Logger {
    public static void log(LogType type, String str, Object... args){
        System.out.printf(type.getIcon() + (str) + "%n", args);
    }
    public static void logAttack(String str, Object... args){
        log(LogType.ATTACK, str, args);
    }

    public static void logInfo(String str, Object... args) {
        log(LogType.INFO, str, args);
    }

    public static void logError(String str, Object... args) {
        log(LogType.ERROR, str, args);
    }

    public static void logWarning(String str, Object... args) {
        log(LogType.WARNING, str, args);
    }
}
