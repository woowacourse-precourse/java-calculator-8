package calculator.domain;

import calculator.exception.InvalidInputException;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculateDomainImpl implements CalculateDomain {

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\r?\n(.*)");
    private static final Pattern DEFAULT_SPLIT = Pattern.compile("[,:]");

    /**
     * 입력된 문자열을 파싱하여 구분자 기준으로 숫자를 분리하고 합산합니다.
     *
     * @param text 구분자와 숫자 문자열
     * @return 숫자의 총합
     * @throws InvalidInputException 입력 형식이 잘못되거나 음수가 포함된 경우
     */
    @Override
    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(text);
        String[] tokens;

        if (matcher.matches()) {
            String custom = matcher.group(1);
            String body = matcher.group(2);
            tokens = body.split(Pattern.quote(custom));
        } else {
            tokens = DEFAULT_SPLIT.split(text);
        }

        int sum = 0;
        for (String token : tokens) {
            if (token.isEmpty()) {
                // 우아한테크코스 테스트는 "1,2," 같은 경우를 허용함
                continue;
            }

            int number;
            try {
                number = Integer.parseInt(token);
            } catch (NumberFormatException e) {
                throw new InvalidInputException("숫자가 아닌 값이 포함되어 있습니다: " + token);
            }

            if (number < 0) {
                throw new InvalidInputException("음수는 허용되지 않습니다: " + number);
            }

            sum += number;
        }

        return sum;
    }
}