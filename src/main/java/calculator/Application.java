package calculator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        try {
            int result = add(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("잘못된 입력입니다: " + e.getMessage());
        }
    }

    private static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] numbers = splitInput(input);
        int sum = 0;

        for (String num : numbers) {
            validate(num);
            sum += Integer.parseInt(num);
        }

        return sum;
    }

    private static String[] splitInput(String input) {
        // 커스텀 구분자 패턴: //;\n1;2;3
        Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(input);

        if (matcher.matches()) {
            String customDelimiter = matcher.group(1);
            String numbers = matcher.group(2);
            return numbers.split(Pattern.quote(customDelimiter));
        }

        // 기본 구분자: 쉼표(,) 또는 콜론(:)
        return input.split(",|:");
    }

    private static void validate(String num) {
        if (num.isEmpty()) {
            throw new IllegalArgumentException("빈 값은 허용되지 않습니다.");
        }

        try {
            int value = Integer.parseInt(num);
            if (value < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + num);
        }
    }
}