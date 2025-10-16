package calculator.parser;

import calculator.domain.Delimiters;
import calculator.domain.Expression;
import calculator.domain.Numbers;

public class NumberParser {

    public Numbers parse(Expression expression) {
        Delimiters delimiters = Delimiters.from(expression);
        String numberString = expression.getNumberString();
        String[] numberStrings = numberString.split(delimiters.toRegex());

        validateNumbers(numberStrings);

        return Numbers.from(numberStrings);
    }

    private void validateNumbers(String[] numberStrings) {
        for (String num : numberStrings) {
            if (!num.matches("\\d+")) {
                throw new IllegalArgumentException();
            }
        }
    }
}
