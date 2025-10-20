package calculator.io;

public class Printer {
    public static void printMessage(String message) {
        System.out.print(message);
    }

    public static void printFormatMessage(String format, Object... args) {
        System.out.printf(format, args);
    }

    public static void printNewLine() {
        System.out.println();
    }
}
