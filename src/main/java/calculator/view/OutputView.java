package calculator.view;

import calculator.common.constant.UIMessage;

public class OutputView {

    public void printPrompt() {
        System.out.println(UIMessage.PROMPT);
    }

    public void printResult(int result) {
        System.out.println(UIMessage.RESULT_PREFIX + result);
    }
}
