package calculator.interfaces.adapter.outbound;

public class CalculatorView {
    private static final String FORMAT = "결과 : %s";
    public void display(int result) {
        System.out.println(FORMAT.formatted(result));
    }
}
