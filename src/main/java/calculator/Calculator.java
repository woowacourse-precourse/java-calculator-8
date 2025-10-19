package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Calculator {

    private String targetString;
    private String delimiter = "[,:]";

    public void run() {
        getUserInput();
        findDelimiter();
        sum();
        printResult();
    }

    private void getUserInput() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        targetString = Console.readLine();
    }

    private void findDelimiter() {
        if (hasCustomDelimiter()) {
            delimiter = getCustomDelimiter();
            cutDelimiter();
        }
    }

    private boolean hasCustomDelimiter() {
        return targetString.indexOf("//") == 0 && targetString.indexOf("\\n") == 3;
    }

    private String getCustomDelimiter() {
        return targetString.substring(2, 3);
    }

    private void cutDelimiter() {
        targetString = targetString.substring(5);
    }

    private void sum() {
    }

    private void printResult() {
    }

}
