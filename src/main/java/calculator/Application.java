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

        //덧셈 계산
        int result = stringAdder(texts);


        //확인용(임시)
        System.out.println("결과 : " + result);

    }

    // 입력값 처리 + 덧셈 계산
    private static int stringAdder(String input) {
        //토큰 선언
        String[] tokens;

        //커스텀 구분 초기화
        Matcher m = Pattern.compile("//(.)(\\\\n)(.*)").matcher(input);

        //합 결과 초기화
        int sum = 0;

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



        for (String t : tokens) {

            sum += Integer.parseInt(t);
        }

        return sum;
    }
}
