package calculator.model;

import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;

public class Calculator {

    // 기본 구분자 선언
    private final Set<Character> defaultDelimiters = Set.of(',', ':');

    public BigInteger calculateSum(String input) {
        validateInput(input);

        // 기본 구분자와 커스텀 구분자를 저장하기 위한 자료구조
        // HashSet을 이용하여 탐색 시 O(1)의 시간복잡도
        Set<Character> delimiters = new HashSet<>(defaultDelimiters);

        input = handleCustomDelimiter(input, delimiters);

        return sumNumbers(input, delimiters);
    }

    // 입력값을 검증하는 함수
    private void validateInput(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력값이 null일 수 없습니다.");
        }
    }

    // 커스텀 구분자를 처리하는 함수
    private String handleCustomDelimiter(String input, Set<Character> delimiters) {
        // 입력 문자가 "//"로 시작하지 않을 경우, 커스텀 구분자는 없음
        if (!input.startsWith("//")) {
            return input;
        }

        // '\' + 'n'인 문자열을 이스케이프 문자인 '\n'으로 변경
        input = input.replace("\\n", "\n");

        if (input.charAt(3) != '\n') {
            throw new IllegalArgumentException("커스텀 구분자 지정 형식이 올바르지 않습니다.");
        }

        char customDelimiter = input.charAt(2);
        if (delimiters.contains(customDelimiter)) {
            throw new IllegalArgumentException("커스텀 구분자는 기본 구분자 외의 문자로 지정해야 합니다. "
                    + "index: " + 2 + ", value: " + customDelimiter);
        } else if (Character.isDigit(customDelimiter)) {
            throw new IllegalArgumentException("커스텀 구분자는 숫자로 지정할 수 없습니다. "
                    + "index: " + 2 + ", value: " + customDelimiter);
        }

        // 커스텀 구분자 저장
        delimiters.add(customDelimiter);

        // 계산해야 할 문자열이 시작되는 인덱스
        return input.substring(4);
    }

    // 합 계산을 수행하는 함수
    private BigInteger sumNumbers(String input, Set<Character> delimiters) {
        BigInteger result = BigInteger.ZERO;
        BigInteger currentNumber = BigInteger.ZERO;

        // 현재 문자가 기본 구분자일 경우 result에 합, 숫자일 경우 자릿수 확장 ex) "11,2:3"
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // 현재 문자가 구분자일 경우
            if (delimiters.contains(ch)) {
                result = result.add(currentNumber);
                currentNumber = BigInteger.ZERO;
            } else if (Character.isDigit(ch)) {
                if (ch == '0' && currentNumber.equals(BigInteger.ZERO)) {
                    throw new IllegalArgumentException("숫자는 양수만 입력 가능합니다. index: " + i + ", value: " + ch);
                }
                currentNumber = currentNumber.multiply(BigInteger.TEN).add(BigInteger.valueOf(ch - '0'));
            } else {
                throw new IllegalArgumentException("존재하지 않는 구분자입니다. index: " + i + ", value: " + ch);
            }
        }
        return result.add(currentNumber);
    }
}
