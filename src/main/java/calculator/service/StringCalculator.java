package calculator.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringCalculator {
    private static final List<Character> DEFAULT_SEPARATORS = Arrays.asList(',', ':');

    /*
     * 문자열 덧셈 계산기 핵심 로직
     * 1. 기본 구분자(, :)와 커스텀 구분자(//x\n)를 지원한다(단일 문자).
     * 2. 커스텀 구분자가 숫자인 경우 예외를 발생시킨다.
     * 3. 구분자 사이가 비어있으면 0으로 처리한다(연속된 구분자 허용).
     * 4. 숫자/구분자 외 문자가 포함되면 예외를 발생시킨다.
     */
    public int calculate(String rawInput) {
        if (rawInput == null) {
            throw new IllegalArgumentException("올바르지 않은 입력 형식입니다. 입력 null");
        }

        // 빈 문자열이면 0 반환
        if (rawInput.isEmpty()) {
            return 0;
        }

        String input = rawInput;
        List<Character> separators = new ArrayList<>(DEFAULT_SEPARATORS);

        // 커스텀 구분자 분리: "//"로 시작하면 커스텀 구분자를 추출하고 리스트에 추가
        if (input.startsWith("//")) {
            input = input.replace("\\n", "\n");
            if (input.length() < 4 || input.charAt(3) != '\n') {
                throw new IllegalArgumentException("올바르지 않은 입력 형식입니다. 커스텀 구분자 형식 오류 : " + input);
            }
            char candidate = input.charAt(2);
            if (Character.isDigit(candidate)) {
                throw new IllegalArgumentException("올바르지 않은 입력 형식입니다. 커스텀 구분자 숫자 사용 불가 : " + candidate);
            }
            separators.add(candidate);
            input = input.substring(4);
        }

        // 문자열 계산: 문자를 순회하며 구분자에서 누적 합산, 숫자는 자릿수 확장
        int result = 0;
        int tempNumber = 0;
        for (char ch : input.toCharArray()) {
            if (separators.contains(ch)) {
                result += tempNumber;
                tempNumber = 0;
            } else if (Character.isDigit(ch)) {
                tempNumber = tempNumber * 10 + (ch - '0');
            } else {
                throw new IllegalArgumentException("올바르지 않은 입력 형식입니다. 계산식 내 이상값 존재 : " + ch);
            }
        }
        result += tempNumber;
        return result;
    }
}


