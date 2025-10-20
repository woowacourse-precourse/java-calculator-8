package calculator.separator;

import java.util.List;

public interface SeparatorStrategy {
    boolean supports(String expression);
    List<Integer> extractOperands(String expression);
}