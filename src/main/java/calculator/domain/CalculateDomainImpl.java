package calculator.domain;

import calculator.exception.IllegalArgumentException;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculateDomainImpl implements CalculateDomain {

    // 패턴은 메서드 내부에 지역 변수로 선언해도 되고,
    // static final로 외부에 빼도 됩니다. 여기서는 외부에 두겠습니다.
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\r?\n(.*)");
    private static final String DEFAULT_DELIMITERS_REGEX = "[,:]";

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
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }

        String[] tokens;

        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(text);
        if (matcher.matches()) {
            String customDelimiter = matcher.group(1); // 구분자
            String numbersText = matcher.group(2);    // 숫자 문자열

            tokens = numbersText.split(Pattern.quote(customDelimiter));
        } else {
            tokens = text.split(DEFAULT_DELIMITERS_REGEX);
        }

        int sum = 0;
        for (String token : tokens) {
            String trimmedToken = token.trim(); // 앞뒤 공백 제거

            int number;
            try {
                number = Integer.parseInt(trimmedToken);

            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
            }

            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }

            sum += number;
        }

        return sum;
    }
}