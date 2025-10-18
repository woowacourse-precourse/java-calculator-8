package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.HashSet;
import java.util.Set;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        String input;

        // 입력 기능
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        input = Console.readLine();

        if (input == null) {
            throw new IllegalArgumentException("입력값이 null일 수 없습니다.");
        }

        // 기본 구분자와 커스텀 구분자를 저장하기 위한 자료구조
        // HashSet을 이용하여 탐색 시 O(1)의 시간복잡도
        Set<Character> delimiters = new HashSet<>(Set.of(',', ':'));

        int index = 0;

        // 입력 문자가 "//"로 시작할 경우, 커스텀 구분자를 저장
        // 문자: 자바의 char 타입으로 표현할 수 있는 값
        if (input.startsWith("//")) {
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

            index = 4;
        }

        // 현재 문자가 기본 구분자일 경우 result에 합, 숫자일 경우 자릿수 확장 ex) "11,2:3"
        int result = 0;
        int currentNumber = 0;
        for (int i = index; i < input.length(); i++) {
            char ch = input.charAt(i);
            // 현재 문자가 구분자일 경우
            if (delimiters.contains(ch)) {
                result += currentNumber;
                currentNumber = 0;
            } else if (Character.isDigit(ch)) {
                if (ch - '0' == 0 && currentNumber == 0) {
                    throw new IllegalArgumentException("숫자는 양수만 입력할 수 있습니다. index: " + i + ", value: " + ch);
                }
                currentNumber = currentNumber * 10 + (ch - '0');
            } else {
                throw new IllegalArgumentException("존재하지 않는 구분자입니다. index: " + i + ", value: " + ch);
            }
        }
        result += currentNumber;

        System.out.println("결과 : " + result);
    }
}
