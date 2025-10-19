package calculator.output.formatter;

public class PlainTextFormatter implements ResultFormatter {

    @Override
    public boolean supports(String format) {
        return format.trim().isEmpty() ||
                format.trim().isBlank() ||
                format.trim().equalsIgnoreCase("default");
    }

    @Override
    public void printResult(int result) {
        System.out.println("결과 : " + result);
    }
}
