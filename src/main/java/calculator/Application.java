package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        Integer result = stringCalculator();
        printResult(result);
    }

    private static Integer stringCalculator() {
        Integer sum = 0;

        printManual();
        String input = getInput();
        String regex = "^//(.+)\\\\n([\\s\\S]*)";
        Matcher matcher = Pattern.compile(regex).matcher(input);
        String delimiters = ",|:";
        if (matcher.find()) {
            String customDelimiter = getCustomDelimiter(matcher);
            input = matcher.group(2);
            delimiters += "|" + customDelimiter;
        }
        String[] tokens = input.split(delimiters);

        ArrayList<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(processToken(token));
        }

        for (Integer number : numbers) {
            sum += number;
        }
        return sum;
    }

    private static void printManual() {
        System.out.println("덧셈할 문자열을 입력해 주세요. ");
    }

    private static String getInput() {
        String input = Console.readLine();
        return input;
    }

    private static String getCustomDelimiter(Matcher matcher) {
        String customDelimiter = matcher.group(1);
        checkOnlyWithChars(customDelimiter);
        checkForbiddenDelimiter(customDelimiter);
        return customDelimiter;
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

    private static void checkOnlyWithChars(String customDelimiter) {
        if (customDelimiter.chars().anyMatch(Character::isDigit)) {
            throw new IllegalArgumentException();
        }
    }

    private static void checkForbiddenDelimiter(String customDelimiter) {
        if (customDelimiter.equals("//")) {
            throw new IllegalArgumentException();
        }
    }

    private static void printResult(Integer result) {
        System.out.println("결과 : " + result);
    }
}
