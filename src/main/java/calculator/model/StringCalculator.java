package calculator.model;

import java.math.BigDecimal;
import java.util.Arrays;

public class StringCalculator {

    private static final String DEFAULT_DELIMITER = ",:";
    private static final String DEFAULT_CUSTOM_DELIMITER = "";
    private static final int MAX_LENGTH_OF_CUSTOM_DELIMITER = 1;
    private static final BigDecimal MIN_OPERAND = BigDecimal.ONE;

    private final ExpressionTokenizer expressionTokenizer;

    public StringCalculator(ExpressionTokenizer expressionTokenizer) {
        this.expressionTokenizer = expressionTokenizer;
    }

    public BigDecimal calculate(String expression, String customDelimiter) {
        validateExpression(expression);
        String validatedDelimiter = validateAndGetCustomDelimiter(customDelimiter);

        String[] operands = expressionTokenizer.getOperands(expression, DEFAULT_DELIMITER + validatedDelimiter);
        BigDecimal[] numbers = parseStringsToBigDecimals(operands);
        validateNumbers(numbers);

        return addAllNumbers(numbers);
    }

    private void validateExpression(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("표현식은 필수입니다.");
        }
    }

    private String validateAndGetCustomDelimiter(String customDelimiter) {
        if (customDelimiter == null) {
            return DEFAULT_CUSTOM_DELIMITER;
        }

        if (customDelimiter.length() > MAX_LENGTH_OF_CUSTOM_DELIMITER) {
            throw new IllegalArgumentException("커스텀 구분자는 단일 문자만 가능합니다.");
        }

        return customDelimiter;
    }

    private BigDecimal[] parseStringsToBigDecimals(String[] strings) {
        try {
            return Arrays.stream(strings)
                    .map(BigDecimal::new)
                    .toArray(BigDecimal[]::new);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형식이 올바르지 않습니다.", e);
        }
    }

    private void validateNumbers(BigDecimal[] numbers) {
        for (BigDecimal number : numbers) {
            if (number.compareTo(MIN_OPERAND) < 0) {
                throw new IllegalArgumentException("숫자들은 양수여야 합니다.");
            }
        }
    }

    private BigDecimal addAllNumbers(BigDecimal[] numbers) {
        BigDecimal sum = BigDecimal.ZERO;
        for (BigDecimal number : numbers) {
            sum = sum.add(number);
        }
        return sum;
    }
}
