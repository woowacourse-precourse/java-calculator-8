package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private String input;
    private List<Integer> numbers;
    private Delimiter delimiter;
    private int result;

    private Calculator(String input, Delimiter delimiter) {
        this.input = input;
        this.delimiter = delimiter;
        this.result = 0;
        this.numbers = new ArrayList<>();
    }

    static Calculator on() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = readLine();
        Calculator calculator = new Calculator(input, Delimiter.from(input));
        calculator.extractNumbers();
        return calculator;
    }

    private boolean isValid(String token) {
        try {
            int number = Integer.parseInt(token);
            if (number < 0) {
                throw new IllegalArgumentException("음의 정수는 입력할 수 없습니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("양의 정수가 아닌 값은 입력할 수 없습니다.");
        }
        return true;
    }

    void extractNumbers() {
        String input = this.input;
        if (input.startsWith("//")) {
            int endIndex = input.indexOf("\\n");
            input = input.substring(endIndex + 2);
        }
        List<String> tokens = delimiter.split(input);
        for (String token : tokens) {
            System.out.println("분리된 수: " + token);
            if (token.isEmpty()) {
                this.numbers.add(0);
            } else {
                if (isValid(token)) {
                    this.numbers.add(Integer.parseInt(token));
                }
            }
        }
    }

    int calculate() {
        for (int number : numbers) {
            result += number;
        }
        System.out.println("결과 : " + result);
        return this.result;
    }

}
