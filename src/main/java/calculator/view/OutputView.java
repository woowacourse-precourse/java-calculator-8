package calculator.view;

public final class OutputView {

    private OutputView() {
    }

    public static void printResult(long result) {
        System.out.println("결과 : " + result);
    }
}