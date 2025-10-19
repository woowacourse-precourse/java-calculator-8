package calculator.model;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    public static final Pattern CUSTOM_PATTERN = Pattern.compile("//(.)\\n(.*)");
    public static final Pattern NEGATIVE_NUMBER_PATTERN = Pattern.compile("-\\d+");

    public BigInteger calculateSum(String input) {
        // 입력값이 null이 아닌지 판단
        validateInput(input);

        // 기본 구분자 선언
        // 기본 구분자와 커스텀 구분자를 저장하기 위한 문자열
        StringBuilder delimitersBuilder = new StringBuilder(",:");
        // 커스텀 구분자에 대한 처리
        String body = handleCustomDelimiter(input, delimitersBuilder);

        String delimiters = delimitersBuilder.toString();

        validateBody(body, delimiters);

        List<BigInteger> numbers = splitNumbers(body, delimiters);

        return sumNumbers(numbers);
    }

    // 입력값을 검증하는 함수
    private void validateInput(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력값이 null일 수 없습니다.");
        }
    }

    // 커스텀 구분자를 처리하는 함수
    private String handleCustomDelimiter(String input, StringBuilder delimitersBuilder) {
        // '\' + 'n'인 문자열을 이스케이프 문자인 '\n'으로 변경
        input = input.replace("\\n", "\n");

        Matcher customPatternMatcher = CUSTOM_PATTERN.matcher(input);
        if (customPatternMatcher.matches()) {
            String customDelimiter = customPatternMatcher.group(1);
            if (delimitersBuilder.indexOf(customDelimiter) != -1) { // 기본 구분자일 경우
                throw new IllegalArgumentException("커스텀 구분자는 기본 구분자 외의 문자로 지정해야 합니다. value: "
                        + customDelimiter);
            } else if (customDelimiter.matches("\\d")) { // 숫자일 경우
                throw new IllegalArgumentException("커스텀 구분자는 숫자로 지정할 수 없습니다. value: "
                        + customDelimiter);
            } else if (customDelimiter.equals("-")) { // '-'일 경우
                throw new IllegalArgumentException("커스텀 구분자는 음수를 표현하는 문자인 '-'로 지정할 수 없습니다. value: "
                        + customDelimiter);
            }

            // 커스텀 구분자 저장
            delimitersBuilder.append(customDelimiter);

            return customPatternMatcher.group(2);
        } else {
            return input;
        }
    }

    // 입력의 body(커스텀 지정 형식 제외 input)를 검증하는 함수
    private void validateBody(String body, String delimiters) {
        // 음수가 존재하는지 확인
        Matcher negativeNumberPatternMatcher = NEGATIVE_NUMBER_PATTERN.matcher(body);
        if (negativeNumberPatternMatcher.find()) {
            String negativeNumber = negativeNumberPatternMatcher.group(); // 매칭된 문자열
            throw new IllegalArgumentException("음수는 허용되지 않습니다. value: " + negativeNumber);
        }

        // 구분자가 정규 표현식의 메타 문자(^, -, ] 등)일 수 있기에 Pattern.quote()를 통해 문자 그대로 사용
        String regex = "[^0-9" + Pattern.quote(delimiters) + "]";
        Pattern invalidCharPattern = Pattern.compile(regex);
        Matcher invalidCharPatternMatcher = invalidCharPattern.matcher(body);
        if (invalidCharPatternMatcher.find()) {
            char invalidChar = invalidCharPatternMatcher.group().charAt(0);
            throw new IllegalArgumentException("구분자가 아닌 문자를 사용할 수 없습니다. value: " + invalidChar);
        }
    }

    // 구분자를 기준으로 분리한 숫자 리스트를 반환하는 함수
    private List<BigInteger> splitNumbers(String body, String delimiters) {
        // 구분자가 정규 표현식의 메타 문자(^, -, ] 등)일 수 있기에 Pattern.quote()를 통해 문자 그대로 사용
        String regex = "[" + Pattern.quote(delimiters) + "]";

        String[] tokens = body.split(regex);
        List<BigInteger> numbers = new ArrayList<>();

        for (String token : tokens) {
            if (!token.isEmpty()) {
                validateToken(token);
                numbers.add(new BigInteger(token));
            }
        }

        return numbers;
    }

    // token이 0인지 검증하는 함수
    private void validateToken(String token) {
        BigInteger number = new BigInteger(token);
        if (number.equals(BigInteger.ZERO)) {
            throw new IllegalArgumentException("0은 허용되지 않습니다. value: " + token);
        }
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
