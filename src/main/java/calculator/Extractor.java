package calculator;

import java.util.regex.Pattern;

public class Extractor {

    private final Pattern pattern = Pattern.compile("(//[^\\da-zA-Z가-힣]\\\\n).*");

    public Delimiter extractDelimiter(String input) {
        validate(input);
        char delimiter = input.charAt(2);
        return new Delimiter(String.valueOf(delimiter));
    }

    private void validate(String input) {
        if (pattern.matcher(input).matches()) {
            return;
        }
        throw new IllegalArgumentException();
    }
}
