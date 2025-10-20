package calculator.model;

import java.math.BigInteger;
import java.util.List;

public class Calculator {

    private final Validator validator;
    private final DelimiterParser delimiterParser;
    private final TokenParser tokenParser;

    public Calculator() {
        validator = new Validator();
        delimiterParser = new DelimiterParser();
        tokenParser = new TokenParser();
    }

    public BigInteger calculateSum(String input) {
        // 입력값이 null이 아닌지 판단
        validator.validateInput(input);

        // 기본 구분자 선언
        // 기본 구분자와 커스텀 구분자를 저장하기 위한 문자열
        StringBuilder delimitersBuilder = new StringBuilder(RegexPatterns.DEFAULT_DELIMITERS);
        // 커스텀 구분자에 대한 처리
        String body = delimiterParser.handleCustomDelimiter(input, delimitersBuilder);
        String delimiters = delimitersBuilder.toString();

        // 커스텀 구분자 지정 형식 이후의 문자열에 대한 검증
        validator.validateBody(body, delimiters);

        // 구분자를 이용해서 양수 Parse
        List<BigInteger> numbers = tokenParser.splitNumbers(body, delimiters);

        return sumNumbers(numbers);
    }

    // 합 계산을 수행하는 함수
    private BigInteger sumNumbers(List<BigInteger> numbers) {
        BigInteger result = BigInteger.ZERO;
        for (BigInteger number : numbers) {
            result = result.add(number);
        }

        return result;
    }
}
