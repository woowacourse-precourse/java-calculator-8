package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Delimiters {

    private final List<String> basicDelimiters;
    private List<String> customDelimiters;

    public Delimiters() {
        this.basicDelimiters = new ArrayList<>(List.of(":", ","));
        this.customDelimiters = new ArrayList<>();
    }

    public void addCustomDelimiter(String parsingTarget) {
        if (isHaveCustomDelimiter(parsingTarget)) {
            customDelimiters.add(parsingTarget.substring(2, 3));
        }
    }

    public String buildSeparator() {
        StringBuilder separator = new StringBuilder();
        separator.append("[");
        for (String delimiter : basicDelimiters) {
            separator.append(delimiter);
        }
        for (String delimiter : customDelimiters) {
            separator.append(delimiter);
        }
        separator.append("]");
        return separator.toString();
    }

    public boolean isHaveCustomerDelimiter() {
        return !customDelimiters.isEmpty();
    }

    private boolean isHaveCustomDelimiter(String origin) {
        if (origin.indexOf("//") == 0 && origin.indexOf("\\n") != 3) {
            throw new IllegalArgumentException("커스텀 구분자가 입력되어야 합니다.");
        }
        return origin.indexOf("//") == 0 && origin.indexOf("\\n") == 3;
    }
}
