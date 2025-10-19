package calculator.view;

public class OutputView {

    private OutputView() {}

    public static void printResult(double value) {
        if (value == (long) value) {
            System.out.println("결과 : " + (long) value);
            return;
        }

        System.out.println("결과 : " + value);
    }
}
