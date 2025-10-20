package calculator.model;

import static calculator.util.Constants.CUSTOM_DELIMITER_PREFIX;
import static calculator.util.Constants.CUSTOM_DELIMITER_SUFFIX;
import static calculator.util.Constants.DEFAULT_DELIMITERS;

import calculator.util.Validations;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Expression {
    private final String value;
    private final List<String> delimiters = new ArrayList<>(Arrays.asList(DEFAULT_DELIMITERS));

    public Expression(String value) {
        this.value = value;

        if (hasCustomDelimiter()) {
            String customDelimiter = extractCustomDelimiter();
            Validations.validateCustomDelimiter(customDelimiter);
            delimiters.add(customDelimiter);
        }

        Validations.validateExpressionContent(getActualExpression(), delimiters.toArray(new String[0]));
    }

    public List<String> getDelimiters() {
        return delimiters;
    }

    public String getActualExpression() {
        if (hasCustomDelimiter()) {
            int idx = value.indexOf(CUSTOM_DELIMITER_SUFFIX) + CUSTOM_DELIMITER_SUFFIX.length();
            return value.substring(idx);
        }
        return value;
    }

    private boolean hasCustomDelimiter() {
        return value.startsWith(CUSTOM_DELIMITER_PREFIX) && value.contains(CUSTOM_DELIMITER_SUFFIX);
    }

    private String extractCustomDelimiter() {
        int start = value.indexOf(CUSTOM_DELIMITER_PREFIX) + CUSTOM_DELIMITER_PREFIX.length();
        int end = value.indexOf(CUSTOM_DELIMITER_SUFFIX);

        Validations.validateCustomDelimiterEnd(end);

        return value.substring(start, end);
    }
}
