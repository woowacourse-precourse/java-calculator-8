package io;

import calculator.DigitSum;
import java.util.Scanner;

public class ConsoleInputHandler implements InputHandler {
    public static final Scanner SCANNER = new Scanner(System.in);
    private final DigitSum digitSum;

    public ConsoleInputHandler(DigitSum digitSum) {
        this.digitSum = digitSum;
    }

    @Override
    public String getInput() {
        String userInput = SCANNER.nextLine();
        String replace = userInput.replace("\\n", " \n");

        int sum = digitSum.sum(replace);
        return String.valueOf(sum);
    }
}
