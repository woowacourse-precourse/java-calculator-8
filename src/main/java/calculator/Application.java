package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요. ");
        String input = Console.readLine();

        // 커스텀 구분자 확인하기
        String regex = "^//(.+)\\\\n([\\s\\S]*)";
        Matcher matcher = Pattern.compile(regex).matcher(input);
        if (matcher.find()) {
            String customDelimeter = matcher.group(1);
            if (Objects.equals(customDelimeter, "-")) {
                throw new IllegalArgumentException();
            }
            String[] tokens = matcher.group(2).split(",|:|" + customDelimeter);

            // 잘못된 값 검증 & 숫자로 변환
            ArrayList<Integer> numbers = new ArrayList();
            for (String token : tokens) {
                try {
                    Integer number = Integer.parseInt(token);
                    numbers.add(number);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException();
                }
            }

            // 합 계산하기
            Integer sum = 0;
            for (Integer number : numbers) {
                sum += number;
            }

            // 결과 출력하기
            System.out.println("결과 : " + sum);
        }
    }
}
