package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.HashSet;
import java.util.Set;

public class Application {

    private static String str;
    private static Set<Character> separator;
    private static int previous;
    private static int answer;

    public static void main(String[] args) {
        init();
        getInput();
        getCustomSeparator();
        parseString();
        printAnswer();
    }

    // 기본 구분자 세팅 및 변수 설정
    private static void init() {
        separator = new HashSet<>();
        separator.add(',');
        separator.add(':');

        previous = 0;
        answer = 0;
    }

    private static void getInput() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        str = Console.readLine();
    }

    //커스텀 구분자가 있는지 검사, 있으면 추가 후 "//" 및 "\n" 제거
    private static void getCustomSeparator() {
        if (str.contains("\\n")) {
            separator.add(str.charAt(2));
            str = str.substring(5);
        }
    }

    //문자열 파싱
    private static void parseString() {
        for (int i = 0; i < str.length(); i++) {
            boolean isDigit = isValid(str.charAt(i));

            if (!isDigit) {
                answer += Integer.parseInt(str.substring(previous, i));
                previous = i + 1;
            }
        }

        if (previous < str.length()) {
            answer += Integer.parseInt(str.substring(previous));
        }
    }

    //숫자, 구분자인지 검사; 이외 문자일 시 exception 발생
    private static Boolean isValid(char c) {
        if (Character.isDigit(c)) {
            return true;
        } else if (separator.contains(c)) {
            return false;
        }

        throw new IllegalArgumentException("잘못된 입력입니다.");
    }

    private static void printAnswer() {
        System.out.println("결과 : " + answer);
    }
}
