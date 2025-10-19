package calculator.view;

public class OutputView {

    private static final String OUTPUT_STRING = "결과 : ";

    public void printResult(int result) {
        System.out.println(OUTPUT_STRING + result);
    }
}
