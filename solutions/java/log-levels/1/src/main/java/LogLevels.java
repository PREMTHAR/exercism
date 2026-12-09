public class LogLevels {
    
    public static String message(String logLine) {
        //System.out.println(logLine);
        return logLine.substring(logLine.indexOf("]:", 1)).replace("]: ","").trim();
        //throw new UnsupportedOperationException("Please implement the (static) LogLevels.message() method");
    }

    public static String logLevel(String logLine) {
        return logLine.substring(logLine.indexOf("[") + 1,logLine.indexOf("]")).toLowerCase();
        //throw new UnsupportedOperationException("Please implement the (static) LogLevels.logLevel() method");
    }

    public static String reformat(String logLine) {
        String firstOne = logLine.substring(logLine.indexOf("]: ") + 2).trim();
        String secondOne = logLine.substring(logLine.indexOf("[") + 1,logLine.indexOf("]")).toLowerCase();
        return firstOne + " (" + secondOne + ")";
//    throw new UnsupportedOperationException("Please implement the (static) LogLevels.reformat() method");
    }


  // LogLevels.message("[ERROR]: Invalid operation");
//    LogLevels.message("[WARNING]: Disk almost full\r\n");
//    LogLevels.logLevel("[ERROR]: Invalid operation");
//    LogLevels.reformat("[INFO]: Operation Completed");
}
