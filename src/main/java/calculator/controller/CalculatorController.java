package calculator.controller;

import camp.nextstep.edu.missionutils.Console;

public class CalculatorController {
    public void run() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        String[] parsed = parse(input);

    }

    public String[] parse(String input) {
        if (input.startsWith("^[,:0-9].*")) {
            return defaultParser(input);
        } else if (input.startsWith("//")) {
            return customParser(input);
        }
        throw new IllegalArgumentException("[ERROR] 입력 형식에 맞지 않습니다.");
    }


    private String[] customParser(String input) {
        return null;
    }

    private String[] defaultParser(String input) {
        return null;
    }
}
