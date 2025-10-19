package calculator;

import java.util.ArrayList;
import java.util.List;

// 입력 문자열을 파싱하고 구분자를 추출하는 클래스
public class InputParser {
    private static final String CUSTOM_L = "//";
    private static final String CUSTOM_R = "\\n";
    private static final String DEFAULT = ",|:";

    // 문자열을 구분자로 분리하여 숫자 배열로 변환
    public List<Integer> parse(String input) {
        if (input == null || input.isEmpty()) {
            return new ArrayList<>();
        }

        // 커스텀 구분자 확인 및 추출
        String delimiter = DEFAULT;
        String numbers = input;

        if (input.startsWith(CUSTOM_L)) {
            int suffixIndex = input.indexOf(CUSTOM_R);
            if (suffixIndex != -1) {
                delimiter = input.substring(CUSTOM_L.length(), suffixIndex);
                numbers = input.substring(suffixIndex + CUSTOM_R.length());
            }
        }

        return split(numbers, delimiter);
    }

    // 문자열을 구분자로 분리하고 정수로 변환
    private List<Integer> split(String numbers, String delimiter) {
        if (numbers.isEmpty()) {
            return new ArrayList<>();
        }

        String[] tokens = numbers.split(delimiter);
        List<Integer> result = new ArrayList<>();

        for (String token : tokens) {
            int number = parseNumber(token);
            isPositive(number);
            result.add(number);
        }

        return result;
    }

    // 문자열을 정수로 변환
    private int parseNumber(String token) {
        try {
            return Integer.parseInt(token.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }
    }

    // 양수인지 검증
    private void isPositive(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
        }
    }
}
