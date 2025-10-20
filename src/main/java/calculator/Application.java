package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해주세요."); //입력 문장
        String input = Console.readLine(); //문자열 입력받기

        try {
            int result = sumNumbers(input);
            System.out.println("결과 : " + result); //결과문
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); //커스텀 구분자 형식이 잘못되었을 때
        } catch (NullPointerException e) {
            System.out.println("정수만 입력해주세요.");
        }
    }

    //사용자로 부터 받은 문자열을 숫자로
    public static int sumNumbers(String input) {
        if (input == null || input.isEmpty()) {
            return 0;  //입력이 비었으면 0 리턴
        }
        // 기본 구분자 설정
        String delimiters = ",:";
        String customDelimiter = "";

        // 커스텀 구분 처리
        if (input.startsWith("//")) { // "//"로 시작하고
            int newLineIndex = input.indexOf("\\n"); // "\n으로 끝나는 위치"
            if (newLineIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 선언 후 \n을 작성해주세요.");
            }

            customDelimiter = input.substring(2, newLineIndex); // 3번째 문자를 커스텀 구분자로
            if (customDelimiter.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 한 글자만 허용됩니다.");
            }

        delimiters += customDelimiter;
        input = input.substring(newLineIndex + 2); //숫자 부분 추출
        }

        String[] tokens = input.split("[" + delimiters + "]"); //정규식으로 모든 구분자 묶기

        int sum = 0; //문자열들을 숫자로 바꾼뒤 덧셈 계산 하기
        for (String token : tokens) {
            token = token.trim();
            if (token.isEmpty()) continue; // 공백 또는 빈 문자열은 무시
            for (char c : token.toCharArray()) { //커스텀 구분자 없을때 기본 구분자만 사용
                if (!Character.isDigit(c)) {
                    throw new IllegalArgumentException("구분자 형식이 잘못되었습니다.");
                }
            }

            if (!token.matches("-?\\d+")) {
                throw new IllegalArgumentException("정수가 아닙니다 : " + token);
            }
            sum += Integer.parseInt(token);
        }
        return sum;

    }
}
