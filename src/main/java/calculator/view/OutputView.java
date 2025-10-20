package calculator.view;

import calculator.common.constant.UiMessage;

public class OutputView {

    public void printPrompt() {
        System.out.println(UiMessage.PROMPT);
    }

    public void printResult(int result) {
        System.out.println(UiMessage.RESULT_PREFIX + result);
    }
}
