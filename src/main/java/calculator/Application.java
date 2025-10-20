package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    private static final Pattern CUSTOM_DELIMITER_PATTERN =
            Pattern.compile("//(.)?(?:\\n|\\\\n)(.*)");
    private static final String DEFAULT_DELIMITERS = ",|:";

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result = add(input);
        System.out.println("결과 : " + result);
    }

    private static int add(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        String[] numbers = split(text); // ⬅️ 2단계에서 이 메서드가 업그레이드됨
        int sum = 0;

        for (String numStr : numbers) {
            int number = parseNumber(numStr);
            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            sum += number;
        }
        return sum;
    }

    private static String[] split(String text) {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(text);

        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            String numbersPart = matcher.group(2);

            if (numbersPart.isEmpty()) {
                return new String[0];
            }
            if (customDelimiter == null) {
                return numbersPart.split(DEFAULT_DELIMITERS, -1);
            }
            return numbersPart.split(Pattern.quote(customDelimiter), -1);
        }
        return text.split(DEFAULT_DELIMITERS, -1);
    }

    private static int parseNumber(String numStr) {
        if (numStr.isEmpty()) {
            return 0;
        }

        try {
            return Integer.parseInt(numStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 값 입력");
        }
    }
}