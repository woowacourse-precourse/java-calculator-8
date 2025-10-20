package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    // 3단계: 커스텀 구분자 정규식 패턴
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\\\\n(.*)");

    // 1단계: 빈 문자열 또는 null 처리
    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 3단계: 커스텀 구분자 확인
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            String numbersString = matcher.group(2);

            return sum(numbersString.split(Pattern.quote(customDelimiter)));
        }

        // 2단계: 기본 구분자 처리
        return sum(input.split("[,:]"));
    }

    // 2단계: 합계 로직을 별도 메서드로 분리
    private int sum(String[] numbers) {
        int totalSum = 0;
        for (String numberStr : numbers) {
            totalSum += parseAndValidate(numberStr);
        }
        return totalSum;
    }

    // 4단계: 예외처리 분리
    private int parseAndValidate(String numberStr) {
        int number;
        try {
            // "1,,2" 처럼 빈 문자열이 들어오는 경우 처리
            if (numberStr.isEmpty()) {
                throw new NumberFormatException();
            }
            number = Integer.parseInt(numberStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자 이외의 값이 포함되었습니다.");
        }

        if (number < 0) {
            throw new IllegalArgumentException("[ERROR] 음수는 입력할 수 없습니다.");
        }
        return number;
    }
}
