package calculator.model;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {

    // 입력값을 검증하는 함수
    public void validateInput(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력값이 null일 수 없습니다.");
        }
    }

    // 입력의 body(커스텀 지정 형식 제외 input)를 검증하는 함수
    public void validateBody(String body, String delimiters) {
        validateNoNegativeNumbers(body);
        validateOnlyAllowedCharacters(body, delimiters);
    }

    // token이 0이 아닌지 검증하는 함수
    public void validateToken(String token) {
        BigInteger number = new BigInteger(token);
        if (number.equals(BigInteger.ZERO)) {
            throw new IllegalArgumentException("0은 허용되지 않습니다. value: " + token);
        }
    }

    // 음수가 존재하지 않는지 검증하는 함수
    private void validateNoNegativeNumbers(String body) {
        Matcher matcher = RegexPatterns.NEGATIVE_NUMBER_PATTERN.matcher(body);
        if (matcher.find()) {
            String negativeNumber = matcher.group();
            throw new IllegalArgumentException("음수는 허용되지 않습니다. value: " + negativeNumber);
        }
    }

    // 구분자와 숫자로 이루어져 있는지 검증하는 함수
    private void validateOnlyAllowedCharacters(String body, String delimiters) {
        // 구분자가 정규 표현식의 메타 문자(^, -, ] 등)일 수 있기에 Pattern.quote()를 통해 문자 그대로 사용
        String regex = "[^0-9" + Pattern.quote(delimiters) + "]";
        Matcher matcher = Pattern.compile(regex).matcher(body);
        if (matcher.find()) {
            char invalidChar = matcher.group().charAt(0);
            throw new IllegalArgumentException("구분자가 아닌 문자를 사용할 수 없습니다. value: " + invalidChar);
        }
    }
}
