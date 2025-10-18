package calculator.domain;

public class DefaultDelimiter extends Delimiter {

    private static final String DEFAULT_DELIMITERS = "[,:]";

    public DefaultDelimiter(String numbers) {
        super(DEFAULT_DELIMITERS, numbers);
    }
}
