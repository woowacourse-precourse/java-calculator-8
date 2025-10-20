package calculator.exception;

public class ExceptionUtils {
    private ExceptionUtils() {
    }

    public static void throwIllegalArgumentException(IllegalArgumentExceptionEnum exception) {
        throw new IllegalArgumentException(exception.getMessage());
    }
}
