package calculator.controller;

import calculator.dto.Delimiters;
import calculator.view.InputView;
import calculator.view.OutputView;
import camp.nextstep.edu.missionutils.Console;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;

public class CalculatorController {

    private final Pattern CUSTOM_DELIMITER_SPECIFIER = Pattern.compile("^//.{1}\\\\n.*");
    private final Pattern DEFAULT_DELIMITER_PATTERN = Pattern.compile("^[,:0-9].*");
    private final Delimiters delimiters;

    public CalculatorController() {
        this.delimiters = new Delimiters(new HashSet<>(Arrays.asList(",", ":")));
    }

    public void run() {
        String input = InputView.input();

        // TODO. 다형성을 활용한 분기처리
        String[] parsed = parse(delimiters, input);

        // TODO. Wrapper 객체로 책임 분리
        List<Integer> numbers = getNumbers(parsed);

        // TODO. SumOperator 객체로 책임 분리
        int answer = sum(numbers);

        // TODO. OutputView로 책임 분리
        OutputView.printResult(answer);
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
                throw new IllegalArgumentException("[ERROR] 숫자가 아닌 문자가 입력되었습니다 = " + string);
            }
        }
        return numbers;
    }

    public String[] parse(Delimiters delimiters, String input) {
        if (input == null) {
            throw new IllegalArgumentException("[ERROR] 입력 값이 null 입니다.");
        }
        if (CUSTOM_DELIMITER_SPECIFIER.matcher(input).matches()) {
            return customParser(delimiters, input);
        }
        if (DEFAULT_DELIMITER_PATTERN.matcher(input).matches()) {
            return defaultParser(delimiters, input);
        }
        if (input.isBlank()) {
            return new String[0];
        }
        throw new IllegalArgumentException("[ERROR] 입력 형식에 맞지 않습니다.");
    }


    private String[] customParser(Delimiters delimiters, String rawInput) {
        String[] split = rawInput.replaceFirst("//", "")
                .split("\\\\n");
        delimiters.addDelimiter(split[0]);
        String input = split[1];
        return input.split(delimiters.getDelimiterToRegex());
    }

    private String[] defaultParser(Delimiters delimiters, String input) {
        return input.split(delimiters.getDelimiterToRegex());
    }

    public int sum(List<Integer> numbers) {
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }
}
