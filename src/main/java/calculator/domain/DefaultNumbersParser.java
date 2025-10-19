package calculator.domain;

public class DefaultNumbersParser extends NumbersParser {

    private static final String DEFAULT_DELIMITERS = "[,:]";

    public DefaultNumbersParser(String numbers) {
        super(DEFAULT_DELIMITERS, numbers);
    }
}
