package calculator.model;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class TokenParser {

    private final Validator validator;

    public TokenParser() {
        this.validator = new Validator();
    }

    // 구분자를 기준으로 분리한 숫자 리스트를 반환하는 함수
    public List<BigInteger> splitNumbers(String body, String delimiters) {
        // 구분자가 정규 표현식의 메타 문자(^, -, ] 등)일 수 있기에 Pattern.quote()를 통해 문자 그대로 사용
        String regex = "[" + Pattern.quote(delimiters) + "]";

        String[] tokens = body.split(regex);
        List<BigInteger> numbers = new ArrayList<>();

        for (String token : tokens) {
            if (!token.isEmpty()) {
                validator.validateToken(token);
                numbers.add(new BigInteger(token));
            }
        }

        return numbers;
    }
}
