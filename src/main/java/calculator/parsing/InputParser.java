package calculator.parsing;

import calculator.validation.NumberParser;

import java.util.Arrays;
import java.util.Map;
import java.util.function.IntBinaryOperator;

public class InputParser {
    private final ParseContext parseContext;
    private final NumberParser numberParser;

    private static final Map<String, IntBinaryOperator> OP_MAP = Map.of(
            "+", Integer::sum,
            "-", (a, b) -> a - b,
            "*", (a, b) -> a * b,
            "/", (a, b) -> {
                if (b == 0) throw new IllegalArgumentException("0으로 나눌 수 없습니다.");
                return a / b;
            }
    );

    public InputParser(ParseContext parseContext, NumberParser numberParser) {
        this.parseContext = parseContext;
        this.numberParser = numberParser;
    }

    private String getRegex() {
        return "[" + parseContext.regexRecord().regex() + "]";
    }

    public int parseAndCompute() {
        String raw = parseContext.inputRecord().raw();

        if (raw == null || raw.trim().isEmpty()) {
            return 0;
        }

        int[] numbers = Arrays.stream(raw.split(getRegex()))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .mapToInt(numberParser::parse)
                .toArray();

        return applyOperation(numbers);
    }

    private int applyOperation(int[] numbers) {
        if (numbers == null || numbers.length == 0) return 0;

        String operator = parseContext.inputMetadata().operator();
        IntBinaryOperator operation = OP_MAP.get(operator);

        if (operation == null) {
            throw new IllegalArgumentException("지원하지 않는 연산자입니다: " + operator);
        }

        return Arrays.stream(numbers)
                .reduce(operation)
                .orElse(0);
    }
}