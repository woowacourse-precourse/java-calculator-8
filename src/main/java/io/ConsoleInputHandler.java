package io;

import calculator.DigitSum;
import camp.nextstep.edu.missionutils.Console;

public class ConsoleInputHandler implements InputHandler {
    private final DigitSum digitSum;

    public ConsoleInputHandler(DigitSum digitSum) {
        this.digitSum = digitSum;
    }

    @Override
    public String getInput() {
        String userInput = Console.readLine();
        String replace = userInput.replace("\\n", " \n");

        int sum = digitSum.sum(replace);
        return String.valueOf(sum);
    }
}
