package calculator.service;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Spliter {
    private final Set<String> delimiters;
    private final String CUSTOM_DELIMITER_START = "//";
    private final String CUSTOM_DELIMITER_END = "\\n";

    public Spliter() {
        this.delimiters = new HashSet<>(Set.of(":", ","));
    }

    /**
     * 사용자 입력을 커스텀 및 기본 구분자로 구분한 list을 반환하는 메서드
     *
     * @param userInput
     * @return List<String> 구분한 문자열 리스트(사용자가 아무것도 입력하지 않으면 "0" 이 담긴 리스트를 반환
     */
    public List<String> splitUserInput(String userInput) {
        if (userInput.isEmpty()) return Arrays.asList("0");
        if (containsCustomDelimiter(userInput)) {
            delimiters.add(getValidCustomDelimiter(userInput));
            int customDelimiterEndIndex = userInput.indexOf(CUSTOM_DELIMITER_END) + 2;
            return Arrays.asList(userInput.substring(customDelimiterEndIndex).split(getRex()));
        }
        return Arrays.asList(userInput.split(getRex()));
    }

    /**
     * 사용자 입력에 커스텀 구분자가 있는지 확인하는 메서드
     *
     * @param userInput
     * @return true : 커스텀 구분자가 있으면, false : 커스텀 구분자가 없으면
     */
    private boolean containsCustomDelimiter(String userInput) {
        if (userInput.length() < 2) return false;
        if (CUSTOM_DELIMITER_START.equals(userInput.substring(0, 2))) {
            validateCustomFormat(userInput);
            return true;
        }
        return false;
    }

    /**
     * 커스텀 구분자 입력 양식 유효성을 판단하는 메서드
     *
     * @param userInput
     */
    private void validateCustomFormat(String userInput) {
        if (!userInput.contains(CUSTOM_DELIMITER_END)) throw new IllegalArgumentException("커스텀 구분자 입력 양식이 잘못됐습니다.");
    }

    /**
     * 사용자 입력에서 유효한 커스텀 구분자만 추출하는 메서드
     *
     * @param userInput
     * @return customDelimiter
     */
    private String getValidCustomDelimiter(String userInput) {
        String customDelimiter = userInput.substring(CUSTOM_DELIMITER_START.length(), userInput.indexOf(CUSTOM_DELIMITER_END));
        if (customDelimiter.trim().isEmpty()) throw new IllegalArgumentException("커스텀 구분자로 공백은 입력할 수 없습니다.");
        if (containsDigit(customDelimiter)) throw new IllegalArgumentException("커스텀 구분자로 숫자는 입력할 수 없습니다.");
        return customDelimiter;
    }

    /**
     * 사용자 입력 split을 위해 기본 및 커스텀 구분자를 포함한 정규식을 반환하는 메서드
     *
     * @return rex;
     */
    private String getRex() {
        String rex = delimiters.stream()
                               .map(Pattern::quote)
                               .collect(Collectors.joining("|"));
        return rex;
    }

    private boolean containsDigit(String str) {
        return str.chars().anyMatch(Character::isDigit);
    }
}
