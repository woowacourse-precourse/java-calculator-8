package calculator.view;

import static calculator.util.Constants.OUTPUT_MESSAGE;

public class OutputView {
    public void printResult(int result) {
        System.out.println(OUTPUT_MESSAGE + result);
    }
}
