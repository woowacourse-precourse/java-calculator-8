package calculator.exception;

public class ExceptionUtils {
    private ExceptionUtils() {
    }

    public static void throwIllegalArgumentException(IllegalArgumentException e) {
        throw new IllegalArgumentException(e.getMessage());
    }
}
