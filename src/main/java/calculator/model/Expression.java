package calculator.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Expression {
    private final String value;
    private final List<String> delimiters = new ArrayList<>(Arrays.asList(",", ":"));

    public Expression(String value) {
        this.value = value;

        if (includesCustomDelimiter()) {
            String customDelimiter = extractCustomDelimiter();
            validateCustomDelimiter(customDelimiter);
            delimiters.add(customDelimiter);
        }

        validateExpression();
    }

    public List<String> getDelimiters() {
        return delimiters;
    }

    private boolean includesCustomDelimiter() {
        return value.startsWith("//") && value.contains("\\n");
    }

    private String extractCustomDelimiter() {
        int start = value.indexOf("//") + 2;
        int end = value.indexOf("\\n");

        if (end == -1) {
            throw new IllegalArgumentException("잘못된 입력입니다. 커스텀 구분자 입력 후 '\\n'을 넣고 다시 시도해주세요.");
        }

        return value.substring(start, end);
    }

    private void validateCustomDelimiter(String customDelimiter) {
        List<String> reserved = Arrays.asList("//", "\\n", "-", ",", ":");
        String numberRegex = ".*[0-9].*";

        for (String res : reserved) {
            if (customDelimiter.contains(res) || customDelimiter.matches(numberRegex)) {
                throw new IllegalArgumentException(
                        "잘못된 구분자입니다. '//', '\\n', '-', ',', ':' 또는 숫자를 제외한 문자를 입력해주세요."
                );
            }
        }
    }

    private void validateExpression() {
        String actual = getActualExpression();

        if (actual.isEmpty()) {
            return;
        }

        StringBuilder regexBuilder = new StringBuilder("[0-9");
        for (String delimiter : delimiters) {
            regexBuilder.append("\\").append(delimiter);
        }
        regexBuilder.append("]*");

        if (!actual.matches(regexBuilder.toString())) {
            throw new IllegalArgumentException("유효하지 않은 문자열이 포함되어 있습니다.");
        }
    }

    public String getActualExpression() {
        if (includesCustomDelimiter()) {
            int idx = value.indexOf("\\n") + 2;
            return value.substring(idx);
        }
        return value;
    }
}