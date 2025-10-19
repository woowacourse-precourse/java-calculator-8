package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해주세요.");
        int sum = 0; // 출력할 값
        String regex = Pattern.quote(",") + "|" + Pattern.quote(":");

        String str = Console.readLine();

        Pattern pattern = Pattern.compile("//(.*?)\\\\n(.*)");
        Matcher matcher = pattern.matcher(str);

        if(matcher.matches()) {
            regex = regex + "|" + Pattern.quote(matcher.group(1));
            str = matcher.group(2);
        }

        // 기본기능 구현 (예외처리 포함)
        try {
            if (!str.isEmpty()) { // 빈 문자열 예외 처리 (0을 출력해야 함)
                String[] numbers = str.split(regex);

                for (String number : numbers) {
                    if (Integer.parseInt(number) < 0) {
                        throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                    }
                    sum += Integer.parseInt(number);
                }
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("입력값이 유효하지 않습니다.", e);
        }

        System.out.println("결과 : " + sum);
    }
}
