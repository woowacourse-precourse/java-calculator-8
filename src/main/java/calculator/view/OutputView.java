package calculator.view;

public class OutputView {

    public static final String OUTPUT_MESSAGE_PREFIX = "결과 : ";

    private OutputView() {
    }

    public static void printOutput(String s) {
        System.out.println(OUTPUT_MESSAGE_PREFIX + s);
    }
}
