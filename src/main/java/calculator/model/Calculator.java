package calculator.model;

import calculator.domain.Delimiters;
import calculator.domain.Numbers;
import java.util.List;

public class Calculator {
    private final DelimitersParser delimitersParser;
    private final DelimiterPrefixRemover prefixRemover;
    private final StringSpliter stringSpliter;
    private final NumbersParser numbersParser;
    private final Operation operation;

    public Calculator(DelimitersParser delimitersParser,
                      DelimiterPrefixRemover prefixRemover,
                      StringSpliter stringSpliter,
                      NumbersParser numbersParser,
                      Operation operation) {
        this.delimitersParser = delimitersParser;
        this.prefixRemover = prefixRemover;
        this.stringSpliter = stringSpliter;
        this.numbersParser = numbersParser;
        this.operation = operation;
    }

    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        Delimiters delimiters = delimitersParser.parse(input);
        String expression = prefixRemover.remove(input);
        List<String> tokens = stringSpliter.split(expression, delimiters.getAllDelimiters());
        Numbers numbers = numbersParser.parse(tokens);

        int result = operation.calculate(numbers.getNumbers());

        return result;
    }
}
