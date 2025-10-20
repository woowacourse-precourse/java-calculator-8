package calculator.view;

public class OutputView {

    private OutputView() {
    }

    public static void printResult(int result) {
        System.out.printf("결과 : %d%n", result);
    }
}
