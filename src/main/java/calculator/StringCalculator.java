package calculator;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\\\\n(.*)");

    public int add(final String text) {
        // 1. 입력값이 null 이거나 비어있으면 0을 반환합니다.
        if(text == null || text.trim().isEmpty()){
            return 0;
        }

        // Matcher를 사용하여 커스텀 구분자 패턴과 일치하는지 확인합니다.
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(text);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1); // 커스텀 구분자
            String numbersPart = matcher.group(2); // 숫자 구분
            return splitAndSum(numbersPart, Pattern.quote(customDelimiter));
        }
        // 커스텀 구분자가 없으면 기본 구분자를 사용하여 계산
        return splitAndSum(text, "[,:]");
    }

    private int splitAndSum(final String text, final String delimiter) {
        // 구분자를 기준으로 문자열을 분리
        String[] numbers = text.split(delimiter);

        // 분리된 각 문자열을 숫자로 변환하고 합계를 구함
        return Arrays.stream(numbers)
                .mapToInt(this::parseAndValidate)
                .sum();
    }

    private int parseAndValidate(final String numberStr) {
        try {
            int number = Integer.parseInt(numberStr.trim());
            // 음수인지 확인하여 예외를 발생시킵니다.
            if(number < 0){
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            return number;
        } catch (NumberFormatException e) {
            // 숫자로 변환할 수 없는 경우 예외를 발생시킵니다.
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
        }
    }
}
