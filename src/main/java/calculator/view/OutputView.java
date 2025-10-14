package calculator.view;

public class OutputView {

    public static final String OUTPUT_MESSAGE_PREFIX = "결과 : ";

    public void printOutput(int sum) {
        System.out.println(OUTPUT_MESSAGE_PREFIX + sum);
    }
}
