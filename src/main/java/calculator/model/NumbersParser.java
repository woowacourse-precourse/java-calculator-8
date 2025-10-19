package calculator.model;

import calculator.domain.Numbers;
import calculator.util.InputValidator;
import java.util.List;
import java.util.stream.Collectors;

public class NumbersParser {
    private final InputValidator validator;

    public NumbersParser(InputValidator validator) {
        this.validator = validator;
    }

    public Numbers parse(List<String> tokens) {
        List<Integer> numbers = tokens.stream()
                .filter(token -> !token.isEmpty())
                .map(this::parseNumber)
                .collect(Collectors.toList());

        return new Numbers(numbers);
    }

    private int parseNumber(String token) {
        try {
            int number = Integer.parseInt(token);
            validator.validate(number);
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 잘못된 형식의 입력입니다.");
        }
    }
}
