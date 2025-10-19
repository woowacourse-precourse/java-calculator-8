package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Calculator {

    private String targetString;
    private String delimiter = "[,:]";
    private int result = 0;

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
        String[] values = extractValues();
        try {
            for (String value : values) {

                int parsedInt = Integer.parseInt(value);

                if (parsedInt < 0) {
                    throw new IllegalArgumentException();
                }

                result += parsedInt;
            }
        } catch (Exception e) {
            throw new IllegalArgumentException();
        }
    }

    private String[] extractValues() {
        if (targetString.isEmpty()) {
            return new String[0];
        }
        return targetString.split(delimiter);
    }

    private void printResult() {
        System.out.println("결과 : " + result);
    }

}
