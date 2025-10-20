package calculator.model;

import static calculator.exception.ErrorMessages.INVALID_CUSTOM_DELIMITER;

import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 문자열 계산기의 구분자를 나타내는 클래스
 */
public class Separator {
    private final List<String> delimiters;
    private final boolean isCustom;

    public Separator(List<String> delimiters, boolean isCustom) {
        validate(delimiters);
        this.delimiters = delimiters;
        this.isCustom = isCustom;
    }

    private void validate(List<String> delimiters) {
        for (String delimiter : delimiters) {
            // 구분자가 하나의 문자가 아닐 경우
            if (delimiter.length() > 1) {
                throw new IllegalArgumentException(INVALID_CUSTOM_DELIMITER);
            }
            // 구분자가 숫자일 경우
            if (delimiter.matches("\\d+")) {
                throw new IllegalArgumentException(INVALID_CUSTOM_DELIMITER);
            }
        }
    }

    public List<String> getDelimiters() {
        return delimiters;
    }

    public boolean isCustom() {
        return isCustom;
    }

    public String toRegex() {
        return delimiters.stream()
                .map(Pattern::quote) // 정규식 특수문자 자동 이스케이프
                .collect(Collectors.joining("|"));
    }
}
