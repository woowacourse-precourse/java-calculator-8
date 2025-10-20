package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요. ");
        String input = Console.readLine();

        String regex = "^//(.+)\\\\n([\\s\\S]*)";
        Matcher matcher = Pattern.compile(regex).matcher(input);
        String delimiters = ",|:";
        if (matcher.find()) {
            String customDelimiter = getCustomDelimiter(matcher);
            input = matcher.group(2);
            delimiters += "|" + customDelimiter;
        }
        String[] tokens = input.split(delimiters);
        System.out.println("delimiters = " + delimiters);
        System.out.println("tokens = " + Arrays.stream(tokens).toList());

        ArrayList<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(processToken(token));
        }

        // 합 계산하기
        Integer sum = 0;
        for (Integer number : numbers) {
            sum += number;
        }

        // 결과 출력하기
        System.out.println("결과 : " + sum);
    }


    private static String getCustomDelimiter(Matcher matcher) {
        String customDelimiter = matcher.group(1);
        checkOnlyWithChars(customDelimiter);
        checkForbiddenDelimiter(customDelimiter);
        System.out.println("customDelimiter = " + customDelimiter);
        return customDelimiter;
    }

    private static void checkForbiddenDelimiter(String customDelimiter) {
        if (customDelimiter.equals("//")) {
            throw new IllegalArgumentException();
        }
    }

    private static void checkOnlyWithChars(String customDelimiter) {
        if (customDelimiter.chars().anyMatch(Character::isDigit)) {
            throw new IllegalArgumentException();
        }
    }

    private static Integer processToken(String token) {
        if (token.equals(" ")) {
            return 0;
        }
        if (!token.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException();
        }
        return Integer.parseInt(token);
    }
}
