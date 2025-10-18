package calculator;

import java.util.List;

/**
 * DTO for java-calculator.
 */
public record Data(
        String input,
        String delimiters,
        List<String> operands
) {
}

