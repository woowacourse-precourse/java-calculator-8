package calculator.view;

import static calculator.constants.OutputViewMessage.ADD_INFO_GUIDANCE;
import static calculator.constants.OutputViewMessage.RESULT_INFO_GUIDANCE;

import calculator.domain.NumberValue;

public class ConsoleOutputView implements OutputView {
    @Override
    public void printAddInfoGuidance() {
        println(ADD_INFO_GUIDANCE.getMessage());
    }

    @Override
    public void printResultInfoGuidance(NumberValue result) {
        print(RESULT_INFO_GUIDANCE.format(result));
    }

    private void print(String msg) {
        System.out.print(msg);
    }

    private void println(String msg) {
        System.out.println(msg);
    }
}
