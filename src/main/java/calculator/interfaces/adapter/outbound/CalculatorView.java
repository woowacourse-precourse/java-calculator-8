package calculator.interfaces.adapter.outbound;

public class CalculatorView {
    private static final String FORMAT = "결과 : %d%n";
    public void display(Number result) {
        System.out.printf(FORMAT.formatted(result.longValue()));
    }
}
