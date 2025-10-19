package calculator.parser;

import calculator.domain.Delimiters;
import calculator.domain.Expression;
import calculator.domain.Numbers;

public class NumberParser {

    public Numbers parse(Expression expression) {
        Delimiters delimiters = Delimiters.from(expression);
        String numberString = expression.getNumberString();
        String[] numberStrings = numberString.split(delimiters.toRegex());
        return Numbers.from(numberStrings);
    }

}
