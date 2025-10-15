package calculator.controller;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class CalculatorController {
    public void run() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        String[] parsed = parse(input);
        List<Integer> numbers = getNumbers(parsed);
        int answer = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("결과: " + answer);

    }

    public List<Integer> getNumbers(String[] parsed) {
        List<Integer> numbers = new ArrayList<>();
        for (String string : parsed) {
            try {
                int number = Integer.parseInt(string);
                if (number < 0) {
                    throw new IllegalArgumentException("[ERROR] 음수는 계산할 수 없습니다.");
                }
                numbers.add(number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 숫자가 아닌 문자가 입력되었습니다.");
            }
        }
        return numbers;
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
