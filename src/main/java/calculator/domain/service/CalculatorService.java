package calculator.domain.service;

import calculator.domain.model.Calculator;
import calculator.io.Input;
import calculator.io.Output;
import calculator.util.DelimiterRegexConstant;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculatorService {

    public void calculateSum() {
        // 초기 실행 메시지 출력
        Output.printOnboardingMessage();

        // 사용자 입력 받기
        String input = Input.getInput();

        // Calculator 인스턴스 생성
        Calculator calculator = Calculator.create();

        // 입력이 빈 문자열이 아닌 경우
        if (!input.isBlank()) {
            String[] numbers = tokenize(input);

            for (String number : numbers) {
                calculator = calculator.sum(number);
            }
        }

        // 결과 출력
        Output.printResult(calculator.getValue());
    }

    // 입력 문자열을 토큰화
    private String[] tokenize(String input) {
        // 커스텀 구분자 패턴 매칭
        Matcher matcher = DelimiterRegexConstant.CUSTOM_INPUT_PATTERN.matcher(input);

        // 커스텀 구분자가 있는 경우
        if (matcher.matches()) {
            String customDelimiter = matcher.group(1);
            String numbersPart = matcher.group(2);

            // 커스텀 구분자가 빈 문자열인 경우 예외 처리
            if (customDelimiter.isBlank()) {
                throw new IllegalArgumentException("커스텀 구분자는 빈 문자열일 수 없습니다.");
            }

            // 커스텀 구분자를 기준으로 토큰화
            String[] tokens = numbersPart.split(Pattern.quote(customDelimiter));
            return processTokens(tokens);
        }

        // 기본 구분자 사용
        String[] tokens = input.split(DelimiterRegexConstant.DEFAULT_DELIMITERS);
        return processTokens(tokens);
    }

    // 토큰 전처리 (양쪽 공백 제거)
    private String[] processTokens(String[] tokens) {
        String[] trimmed = Arrays.stream(tokens)
            .map(String::trim)
            .toArray(String[]::new);

        validateTokens(trimmed);

        return trimmed;
    }

    // 토큰 유효성 검사 (정수 형식 확인)
    private void validateTokens(String[] tokens) {
        for (String token : tokens) {
            if (!token.matches(DelimiterRegexConstant.NUMBER_REGEX)) {
                throw new IllegalArgumentException("유효하지 않은 숫자 형식이 포함되어 있습니다.");
            }
        }
    }

}
