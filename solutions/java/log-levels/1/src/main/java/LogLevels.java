public class LogLevels {
    
    public static String message(String logLine) {
        
        return logLine.substring(logLine.indexOf(" ")).strip();
    }

    public static String logLevel(String logLine) {
        
        return logLine.substring(1,logLine.indexOf("]")).toLowerCase();
    }

    public static String reformat(String logLine) {
        
        return LogLevels.message(logLine) + " (" + LogLevels.logLevel(logLine) + ")";
    }
}
