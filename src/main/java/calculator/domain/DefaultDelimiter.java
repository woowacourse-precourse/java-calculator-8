package calculator.domain;

public class DefaultDelimiter implements Delimiter {

    private static final String DEFAULT_DELIMITERS = "[,:]";

    @Override
    public String getDelimiter() {
        return DEFAULT_DELIMITERS;
    }
}
