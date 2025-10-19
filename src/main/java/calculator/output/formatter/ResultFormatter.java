package calculator.output.formatter;

public interface ResultFormatter {
    boolean supports(String format);

    void printResult(int result);
}
