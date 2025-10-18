package calculator;

import java.util.HashSet;
import java.util.Set;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        String input = "//;\n1;2;3";

        // 커스텀 구분자를 받아서 저장하기 위한 자료구조
        // 커스텀 구분자와 기본 구분자가 같은 경우를 고려하여 HashSet 선정
        Set<Character> delimiters = new HashSet<Character>();

        // 기본 구분자 저장
        delimiters.add(',');
        delimiters.add(':');

        // 입력 문자가 "//"로 시작할 경우, 커스텀 구분자를
        if (input.startsWith("//")) {
            char customDelimiter = input.charAt(2);
            delimiters.add(customDelimiter);
            input = input.substring(4);
        }

        // 현재 문자가 기본 구분자일 경우 result에 합, 숫자일 경우 자릿수 확장 ex) "11,2:3"
        int result = 0;
        int currentNumber = 0;
        for (char ch : input.toCharArray()) {
            // 현재 문자가 구분자일 경우
            if (delimiters.contains(ch)) {
                result += currentNumber;
                currentNumber = 0;
            } else {
                currentNumber = currentNumber * 10 + (ch - '0');
            }
        }
        result += currentNumber;

        System.out.println(result);
    }
}
