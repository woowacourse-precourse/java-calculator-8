package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.Set;
import java.util.HashSet;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String input = Console.readLine();

        //구분자를 저장하는 변수
        Set<Character> delimiter = new HashSet<>(Set.of(',', ':'));

        //커스텀 구분자인지 확인 후 추가
        //하나의 문자만을 커스텀 구분자로 입력 받음 (잘못된 값일 시 IllegalArgumentException 발생)
        if (input.startsWith("//")) {
            int idx = input.indexOf("\\n");

            if (idx != 3) {
                throw new IllegalArgumentException("커스텀 구분자가 문자가 아닙니다.");
            }

            char custom = input.charAt(2);
            delimiter.add(custom);
            input = input.substring(idx + 2);
        }

        //문자열의 문자 하나씩 검사하며 옳바른 양식의 문자열이면 포함하고 있는 모든 숫자의 합을 저장
        int num = 0;
        int result = 0;
        int n = input.length();

        for (int i = 0; i < n; ++i) {
            char c = input.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + c - '0';
            } else if (delimiter.contains(c)) {
                result += num;
                num = 0;
            } else {
                throw new IllegalArgumentException("잘못된 양식의 문자열입니다.");
            }
        }

        //마지막 숫자를 최종적으로 더함
        result += num;

        System.out.println("결과 : " + result);
    }
}
