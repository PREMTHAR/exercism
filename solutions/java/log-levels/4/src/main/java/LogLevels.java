import static java.lang.String.format;

public class LogLevels {
    
    public static String message(String logLine) {
        return logLine.substring(logLine.indexOf("]:", 1)).replace("]: ","").trim();
        //throw new UnsupportedOperationException("Please implement the (static) LogLevels.message() method");
    }

    public static String logLevel(String logLine) {
        return logLine.substring(logLine.indexOf("[") + 1,logLine.indexOf("]")).toLowerCase();
        //throw new UnsupportedOperationException("Please implement the (static) LogLevels.logLevel() method");
    }

    public static String reformat(String logLine) {
//        String firstOne = message(logLine);
//        String secondOne = logLevel(logLine);
//        return firstOne + " (" + secondOne + ")";
        return format("%s (%s)", message(logLine), logLevel(logLine));
//    throw new UnsupportedOperationException("Please implement the (static) LogLevels.reformat() method");
    }
}
