package calculator;

public class Splitter {
    public static final String SEPARATOR = ",|:";

    public String[] splitWithSeparator(String value) {
        return value.split(SEPARATOR);
    }
}
