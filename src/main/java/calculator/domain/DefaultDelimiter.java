package calculator.domain;

public class DefaultDelimiter implements Delimiter {

    private final String delimiter;

    public DefaultDelimiter(String delimiter) {
        this.delimiter = delimiter;
    }

    public String getDelimiter() {
        return delimiter;
    }
}
