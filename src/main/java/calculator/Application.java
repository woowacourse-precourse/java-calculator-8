package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        //입력 요청 메시지
        System.out.println("덧셈할 문자열을 입력해 주세요.: ");

        //입력 받기
        String texts = Console.readLine();

        //덧셈 메소드 호출
        int result = stringAdder(texts);


        //확인
        System.out.println("결과 : " + result);

    }

    // 입력값 처리 + 덧셈 계산
    private static int stringAdder(String input) {
        //토큰 선언
        String[] tokens;

        //커스텀 구분
        Matcher m = Pattern.compile("//(.)(\\\\n)(.*)").matcher(input);



        //빈 문자열이면 0 반환
        if (input.isEmpty()) {
            return 0;
        }
        //커스텀 구분자
        if (m.find()) {
            String delimiter = m.group(1);
            String numbers = m.group(3);
            tokens = numbers.split(delimiter);

        } else {
            //기본 구분자: 쉼표(,) or 콜론(:)
            tokens = input.split(",|:");
            }

        //합 결과 초기화
        int sum = 0;

        //덧셈
        for (String t : tokens) {
            //예외 1. 비어 있는 값이 들어온 경우 (예: "1,,2")
            if (t.isEmpty()) {
                throw new IllegalArgumentException("비어있는 값이 있습니다.");
            }

            int num;

            try {
                num = Integer.parseInt(t);
            } catch (NumberFormatException e) {
                // 예외 2. 숫자가 아닌 값이 들어온 경우
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + t);
            }

            //예외 3. 음수가 들어온 경우
            if (num < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
            }

            sum += num;
        }

        return sum;
    }
}
