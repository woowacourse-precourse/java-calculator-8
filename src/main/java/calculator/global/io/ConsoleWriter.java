package calculator.global.io;

import calculator.global.constant.Messages;

public class ConsoleWriter {
    public void printPrompt() {
        System.out.println(Messages.PROMPT);
    }

    public void printResult(long sum) {
        System.out.println(Messages.RESULT_PREFIX + sum);
    }
}
