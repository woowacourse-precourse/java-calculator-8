package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Calculator {

    private String targetString;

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
    }

    private void sum() {
    }

    private void printResult() {
    }

}
