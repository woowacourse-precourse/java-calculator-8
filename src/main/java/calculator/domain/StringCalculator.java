package calculator.domain;

public class StringCalculator {

    private final Parser parser;

    public StringCalculator(Parser parser) {
        this.parser = parser;
    }

    public int sum(String text) {

        String[] stringNumbers = parser.parse(text);
        Numbers numbers = new Numbers(stringNumbers);

        return numbers.sum();
    }

}
