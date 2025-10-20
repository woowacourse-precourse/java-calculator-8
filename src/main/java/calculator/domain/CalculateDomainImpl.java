package calculator.domain;

import calculator.exception.IllegalArgumentException;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class CalculateDomainImpl implements CalculateDomain {

    /**
     * 문자열을 입력받아 덧셈 결과를 반환합니다.
     * 모든 파싱, 검증, 합산 로직이 이 메서드 내에 포함됩니다.
     *
     * @param text 덧셈할 문자열
     * @return 덧셈 결과
     * @throws IllegalArgumentException 숫자가 아닌 값, 음수가 포함된 경우
     */
    @Override
    public int calculate(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        // 구분자 목록 초기화
        List<Character> delimiters = new ArrayList<>();
        delimiters.add(',');
        delimiters.add(':');

        // 커스텀 구분자 처리
        String numbers = input;
        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf('\n');
            if (newlineIndex <= 2) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }
            String custom = input.substring(2, newlineIndex);
            if (custom.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 1글자여야 합니다.");
            }
            delimiters.add(custom.charAt(0));
            numbers = input.substring(newlineIndex + 1);
        }

        // 정규식 구분자 조합
        StringBuilder regexBuilder = new StringBuilder("[");
        for (char c : delimiters) {
            if ("\\.^$|?*+()[]{}".indexOf(c) >= 0) {
                regexBuilder.append("\\");
            }
            regexBuilder.append(c);
        }
        regexBuilder.append("]");
        String regex = regexBuilder.toString();

        // 분리
        String[] tokens = numbers.split(regex, -1);
        if (tokens.length == 0) {
            throw new IllegalArgumentException("입력에 숫자가 없습니다.");
        }

        Pattern digits = Pattern.compile("^\\d+$");
        int sum = 0;

        for (String token : tokens) {
            String trimmed = token.trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("연속된 구분자 또는 비어 있는 항목이 존재합니다.");
            }
            if (!digits.matcher(trimmed).matches()) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + trimmed);
            }

            int value;
            try {
                value = Integer.parseInt(trimmed);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("정수 범위를 벗어났습니다: " + trimmed);
            }

            if (value <= 0) {
                throw new IllegalArgumentException("양의 정수만 입력할 수 있습니다: " + trimmed);
            }

            sum += value;
        }

        return sum;
    }
}