package calculator;

import java.util.HashSet;
import java.util.Set;

public class Application {

    private static String str;
    private static Set<Character> separator;
    private static int previous;
    private static int answer;

    public static void main(String[] args) {
        init();
    }

    // 기본 구분자 세팅 및 변수 설정
    private static void init() {
        separator = new HashSet<>();
        separator.add(',');
        separator.add(':');

        previous = 0;
        answer = 0;
    }
}
