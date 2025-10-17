package calculator.view;

public class OutputView {

    private static final String OUTPUT_INFORMATION = "결과 : ";

    private OutputView() {
    }

    public static OutputView create() {
        return new OutputView();
    }

    public void printResultNum(int resultNum) {
        System.out.print(OUTPUT_INFORMATION + resultNum);
    }
}
