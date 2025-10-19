package calculator;

/**
 * DTO for java-calculator.
 */
public record Data(
        InputString input,
        DelimiterString delimiters,
        OperandList operands
) {
}
