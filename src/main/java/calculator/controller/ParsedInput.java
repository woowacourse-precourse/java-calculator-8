package calculator.controller;

public record ParsedInput(
        String expression,
        String customDelimiter
) {
}
