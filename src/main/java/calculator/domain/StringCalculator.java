package calculator.domain;

public class StringCalculator {

    private final StringParser stringParser = new StringParser();

    public int add(String userInput) {
        ExtractedNumbers numbers = stringParser.parse(userInput);

        return numbers.sum();
    }
}
