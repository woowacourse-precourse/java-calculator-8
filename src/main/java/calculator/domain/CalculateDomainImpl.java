package calculator.domain;

import calculator.exception.IllegalArgumentException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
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
    public int calculate(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }

        String delimiter = "[,:]";
        String numbersText = text;

        // 커스텀 구분자 확인
        Matcher matcher = Pattern.compile("^//(.)\n(.*)").matcher(text);
        if (matcher.find()) {
            // 정규식 특수문자를 구분자로 사용할 경우를 대비해 Pattern.quote 사용
            delimiter = Pattern.quote(matcher.group(1));
            numbersText = matcher.group(2);
        }

        // 문자열을 분리하고, 숫자로 변환하며, 음수인지 검사한 후 합계를 구합니다.
        return Arrays.stream(numbersText.split(delimiter))
                .map(String::trim)
                .filter(s -> !s.isEmpty()) // 빈 문자열이 생기는 경우 필터링
                .mapToInt(s -> {
                    try {
                        int num = Integer.parseInt(s);
                        if (num < 0) {
                            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                        }
                        return num;
                    } catch (NumberFormatException e) {
                        // 요구사항에 따라 잘못된 값(숫자가 아닌 문자) 입력 시 IllegalArgumentException 발생
                        throw new IllegalArgumentException("유효하지 않은 숫자가 문자열에 포함되어 있습니다.", e);
                    }
                })
                .sum();
    }
}