package calculator;

import java.util.LinkedHashSet;
import java.util.Set;

public class Delimiters {
    // 중복을 무시하기 위해서 Set으로 구분자의 조합을 구성
    private final Set<Character> delimiterChars = new LinkedHashSet<>();

    // 생성자로 기본 구분자 ","와 ":"를 추가
    public Delimiters() {
        add(',');
        add(':');
    }

    // 구분자를 추가하는 메서드
    public void add(char delimiter) {
        delimiterChars.add(delimiter);
    }

    // 정규 표현식의 특수한 문자를 무시하도록 pattern 설계
    public String toRegexClass() {
        StringBuilder pattern = new StringBuilder("[");
        for (char ch : delimiterChars) {
            appendEscapedCharacter(pattern, ch);
        }
        pattern.append("]");
        return pattern.toString();
    }

    // 특수 문자를 문자 그대로 받아들이도록 앞 부분에 "\"를 추가하여서 pattern에 더함
    private void appendEscapedCharacter(StringBuilder pattern, char ch) {
        if (isMetaCharacter(ch)) {
            pattern.append('\\');
        }
        pattern.append(ch);
    }

    // 정규표현식의 특수 문자에 포함되는지 확인
    /*
        ^ = 문자열 시작, $ = 문자열 끝
        . = 줄바꿈 문자 제외 모든 문자
        | = or을 의미
        * = 앞 문자 0번 이상 반복을 의미
        + = 앞 문자 1번 이상 반복을 의미
        ? = 앞 문자가 나올수도 나오지 않을수도 있다는 것을 의미
        () = 그룹화 지정
        [] = 문자 클래스, 대괄호 내부의 문자 1개와 매칭
        {} = 반복 횟수를 지정
        - = []내부에서 사용되어 문자의 범위를 의미
        \ = 특수 문자의 특수 기능을 해제
    */
    private boolean isMetaCharacter(char ch) {
        return "^$.|*+?()[]{}-\\".indexOf(ch) >= 0;
    }
}


