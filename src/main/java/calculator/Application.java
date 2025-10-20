package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    private static final String DEFAULT_DELIMITERS = ",|:"; // 기본 구분자

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        try {
            int result = calculate(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    private static int calculate(String input) {
        // input 값이 null 이거나 비어있을때 0을 반환
        if (input == null || input.isEmpty()){
            return 0;
        }

        String[] numbers = delimiter(input);
        return sum(numbers);
    }

    private static String[] delimiter(String input) {
        // 커스텀 구분자 정규식 처리(어떤 구분자가 들어와도 사용 가능)
        Matcher matcher = Pattern.compile("//(.*)\n(.*)").matcher(input);
        if (matcher.matches()) {
            String customDel = Pattern.quote(matcher.group(1));// 특수문자 포함 안전 처리
            String numbers = matcher.group(2);

            return numbers.split(customDel);
        }
        // 기본 구분자 처리
        return input.split(DEFAULT_DELIMITERS);
    }

    private static int sum(String[] numbers){
        int total = 0;

        for (String num : numbers) {
            total += positiveNumber(num);
        }

        return total;
    }

    private static int positiveNumber(String str) {
        // 음수거나 숫자가 아닌 값 예외 처리
        try {
            int number = Integer.parseInt(str);
            if (number < 0){
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다 : " + str);
        }

    }
}
