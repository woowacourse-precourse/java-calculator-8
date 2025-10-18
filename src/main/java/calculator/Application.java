package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = Console.readLine();

        // 지정된 구분자 목록을 set로 정의
        StringBuilder delimiters = new StringBuilder(":,");
        Set<Character> allowedDelimiters = new HashSet<>();
        allowedDelimiters.add(',');
        allowedDelimiters.add(':');

        // 커스텀 구분자 검사
        if (str.contains("//") && str.contains("\\n")) {
            char customDelimiter = str.charAt(2);
            delimiters.append(customDelimiter);
            allowedDelimiters.add(customDelimiter);

            // 커스텀 구분자 인식 후 "//?\n" 부분 제외
            str = str.substring(5);
        }

        // 입력된 문자가 지정된 구분자인지 검사
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            if (Character.isDigit(currentChar)) {
                continue;
            }
            if (allowedDelimiters.contains(currentChar)) {
                continue;
            }
            throw new IllegalArgumentException("지정되지 않은 구분자가 포함되어 있습니다.");
        }

        // StringTokenizer를 이용해 문자열을 토큰화
        StringTokenizer tokenizer = new StringTokenizer(str, delimiters.toString());

        int sum = 0;

        // 토큰이 남아있을 때 까지 반복
        while (tokenizer.hasMoreTokens()) {
            int num = Integer.parseInt(tokenizer.nextToken());

            // 입력한 숫자가 양수인지 검사
            if (num <= 0){
                throw new IllegalArgumentException("양수를 입력하세요.");
            }

            sum += num;
        }

        System.out.println("결과 : " + sum);
    }
}
