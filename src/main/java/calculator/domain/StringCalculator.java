package calculator.domain;

import calculator.parser.DelimiterParser;
import calculator.parser.ExpressionTokenizer;
import calculator.validator.NumberValidator;

import java.util.List;

public class StringCalculator {

    private final NumberValidator validator = new NumberValidator();

    public int calculate(String expression) {
        if (expression==null || expression.isBlank()) {
            return 0;
        }

        DelimiterParser.DelimiterParseResult parseResult = DelimiterParser.parse(expression);
        List<String> tokens = new ExpressionTokenizer().tokenize(parseResult.getBody(), parseResult.getCustom_delimiters());

        return tokens.stream()
                .mapToInt(validator::toInteger).sum();
    }
}
