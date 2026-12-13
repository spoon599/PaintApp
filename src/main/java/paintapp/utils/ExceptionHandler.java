package paintapp.utils;

/**
 * Provides formatted exception reporting for application errors.
 */
public class ExceptionHandler {

    /**
     * Prints a formatted exception message to the standard error stream, including the method, source file, and line number.
     * @param e the exception to report
     */
    public static void printFormattedException(Exception e) {
        StackTraceElement trace = e.getStackTrace()[0];
        System.err.println("""
            %s%s Failed: %s
            File: %s
            Line: %d%s"""
            .formatted(
                "\u001B[31m", trace.getMethodName(), e.getMessage(),
                trace.getFileName(),
                trace.getLineNumber(), "\u001B[0m"
            )
        );
    }

}
