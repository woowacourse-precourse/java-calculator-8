package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // 입력 받기
        String input = Console.readLine();

        // 빈 입력 예외 처리
        if(input == null || input.isEmpty()) {
            System.out.println("0");
            return;
        }

        // 기본 구분자 설정
        String delimiter = "[,;]";

        // 커스텀 구분자 확인
        if (input.startsWith("//")) {
            // 커스텀 구분자 위치 확인 (문자열로 들어온 \n 인지 아니면 개행문자로 들어오는지)
            int delimiterEndIndex = input.indexOf("\n");
            if (delimiterEndIndex == -1) { // 실제 개행문자가 아니라 '\n' 문자일 때
                delimiterEndIndex = input.indexOf("\\n");
            }

            // 구분자 추출
            delimiter = input.substring(2, delimiterEndIndex); // "// 다음부터 \n 전에 있는 것이 커스텀 구분자" : index 2부터 ~
            // "\\"(문자열로 들어옴)이면 2글자 추가해서 건너뛰고 아니면(진짜 개행) 이면 1글자 추가해서 건너뜀
            input = input.substring(delimiterEndIndex + (input.charAt(delimiterEndIndex) == '\\' ? 2 : 1));
        }

        // Pattern.quote() : 정규식 아닌 '문자 그대로' 의미로 해석
        // 기본 구분자 => 그대로 진행 / 커스텀 구분자 => 정규식 문법으로 해석하게 됨으로 Pattern.quote 으로 문자 그대로 해석할 수 있게 변환
        String[] tokens = input.split( delimiter.equals("[,;]") ? delimiter : java.util.regex.Pattern.quote(delimiter) );

        // 덧셈
        int sum = 0;
        for(String token: tokens) {
            if (token.isEmpty()) continue;
            int number = Integer.parseInt(token.trim());

            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
            }

            sum += number;
        }

        System.out.println("결과 : " + sum);
    }
}
