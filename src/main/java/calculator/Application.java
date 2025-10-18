package calculator;

import java.util.HashSet;
import java.util.Set;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        String input = "1,2:3";

        // 현재 문자가 기본 구분자일 경우 result에 합, 숫자일 경우 자릿수 확장 ex) "11,2:3"
        int result = 0;
        int currentNumber = 0;
        for (char ch : input.toCharArray()) {
            if (ch == ',' || ch == ':') {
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
