package calculator;

public class Calculator {
    private final Parser parser;

    public Calculator(Parser parser) {
        this.parser = parser;
    }

    public NumberValue addAll(String input) {
        NumberValues parsedNumbers = parser.parse(input);
        return addAll(parsedNumbers);
    }

    public NumberValue addAll(NumberValues numberValues) {
        return numberValues.addAll();
    }

}
