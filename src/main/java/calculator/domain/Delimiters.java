package calculator.domain;

import calculator.exception.ExceptionMessage;
import calculator.exception.IllegalDelimiterException;
import java.util.ArrayList;
import java.util.List;

public class Delimiters {

    private final List<Character> defaultDelimiters;
    private List<Character> customDelimiters;

    public Delimiters() {
        this.defaultDelimiters = new ArrayList<>(List.of(':', ','));
        this.customDelimiters = new ArrayList<>();
    }

    public String buildSeparator() {
        StringBuilder separator = new StringBuilder();
        separator.append("[");
        for (Character delimiter : defaultDelimiters) {
            separator.append(delimiter);
        }
        for (Character delimiter : customDelimiters) {
            separator.append(delimiter);
        }
        separator.append("]");
        return separator.toString();
    }

    public boolean isHaveCustomerDelimiter() {
        return !customDelimiters.isEmpty();
    }

    public boolean isValidCustomDelimiter(String origin) {
        if (!origin.startsWith("//")) {
            return false;
        }
        if (!origin.contains("\\n")) {
            throw new IllegalDelimiterException(ExceptionMessage.WRONG_CUSTOM_DELIMITER_FORMAT);
        }
        if (origin.indexOf("\\n") == 2) {
            throw new IllegalDelimiterException(ExceptionMessage.EMPTY_CUSTOM_DELIMITER);
        }
        return true;
    }

    public void parseCustomDelimiterAndSave(String origin) {
        int customEndIdx = origin.indexOf("\\n");
        for (int i = 2; i < customEndIdx; i++) {
            checkCustomDelimiterCondition(origin.charAt(i));
            addCustomDelimiter(origin.charAt(i));
        }
    }

    public List<Character> getCustomDelimiters() {
        return customDelimiters;
    }

    private void checkCustomDelimiterCondition(char customDelimiter) {
        if (Character.isDigit(customDelimiter)) {
            throw new IllegalDelimiterException(ExceptionMessage.DELIMITER_CONTAINS_NUMBER);
        }
        if (customDelimiters.contains(customDelimiter)) {
            throw new IllegalDelimiterException(ExceptionMessage.DUPLICATED_CUSTOM_DELIMITER);
        }
        if (defaultDelimiters.contains(customDelimiter)) {
            throw new IllegalDelimiterException(ExceptionMessage.DEFAULT_DELIMITER_NOT_ALLOWED);
        }
    }

    private void addCustomDelimiter(Character customDelimiter) {
        customDelimiters.add(customDelimiter);
    }
}
