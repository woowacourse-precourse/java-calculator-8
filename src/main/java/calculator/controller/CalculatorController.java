package calculator.controller;

import calculator.converter.IntegerConverter;
import calculator.dto.Delimiters;
import calculator.parser.CustomParser;
import calculator.parser.DefaultParser;
import calculator.parser.Parser;
import calculator.view.InputView;
import calculator.view.OutputView;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;

public class CalculatorController {
    private static final Pattern CUSTOM_DELIMITER_SPECIFIER = Pattern.compile("^//.{1}\\\\n.*");
    private static final Pattern DEFAULT_DELIMITER_PATTERN = Pattern.compile("^[,:0-9].*");

    private final Delimiters delimiters;
    private final IntegerConverter converter;

    public CalculatorController() {
        this.delimiters = new Delimiters(new HashSet<>(Arrays.asList(",", ":")));
        this.converter = new IntegerConverter();
    }

    public void run() {
        String input = InputView.input();

        Parser parser = createParser(input);
        String[] parsed = parser.parse(delimiters, input);

        List<Integer> numbers = converter.getNumbers(parsed);

        // TODO. SumOperator 객체로 책임 분리
        int answer = sum(numbers);

        // TODO. OutputView로 책임 분리
        OutputView.printResult(answer);
    }

    Parser createParser(String input) {
        if (CUSTOM_DELIMITER_SPECIFIER.matcher(input).matches()) {
            return new CustomParser();
        }
        if (DEFAULT_DELIMITER_PATTERN.matcher(input).matches() || input.isBlank()) {
            return new DefaultParser();
        }
        throw new IllegalArgumentException("[ERROR] 입력 형식에 맞지 않습니다.");
    }


    public int sum(List<Integer> numbers) {
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }
}
