package calculator.view;

public class OutputView {
    private final String prefix = "결과 : ";

    public void printResult(Long result) {
        System.out.println(prefix + result);
    }
}
