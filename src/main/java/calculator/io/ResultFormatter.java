package calculator.io;

public interface ResultFormatter {
    boolean supports(String format);
    void printResult(int result);
}
