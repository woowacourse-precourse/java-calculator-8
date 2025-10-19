package calculator.model.domain;

import static calculator.util.Constants.CUSTOM_DELIMITER_PATTERN;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Delimiters {

    private final Set<String> delimiters;

    public Delimiters() {
        this.delimiters = new HashSet<>();
        addDefaultDelimiters();
    }

    private void addDefaultDelimiters() {
        delimiters.add(",");
        delimiters.add(":");
    }

    public String extractCustomDelimiter(String input) {
        Pattern customDelimiterPattern = Pattern.compile(CUSTOM_DELIMITER_PATTERN);
        Matcher matcher = customDelimiterPattern.matcher(input);

        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            validateCustomDelimiter(customDelimiter);
            delimiters.add(customDelimiter);
            return matcher.group(2);
        }

        return input;
    }

    private void validateCustomDelimiter(String delimiter) {
        if (delimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 1글자만 가능합니다.");
        }
    }

    public String getDelimiterPattern() {
        return String.join("|", delimiters.stream()
                .map(Pattern::quote)
                .toArray(String[]::new));
    }
}
