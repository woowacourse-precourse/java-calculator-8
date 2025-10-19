package calculator;

public class Delimiter {

    private static final String DEFAULT1 = ",";
    private static final String DEFAULT2 = ":";
    private final String[] delimiter;

    public Delimiter(String delimiter) {
        validate(delimiter);
        this.delimiter = new String[]{DEFAULT1, DEFAULT2, delimiter};
    }

    private void validate(String delimiter) {
        if (delimiter.length() != 1) {
            throw new IllegalArgumentException();
        }
    }
}
