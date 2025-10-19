package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Application {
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
        return sumNumbers(splitNumbers(text));
    }

    private static String[] splitNumbers(String text) {
        Matcher matcher = Pattern.compile("//(.*)(?:\\\\n|\n)(.*)").matcher(text);

        if (matcher.matches()) {
            String delimiter = matcher.group(1);
            String numbersText = matcher.group(2);

            if (numbersText.isEmpty()) {
                return new String[0];
            }
            return numbersText.split(Pattern.quote(delimiter), -1);
        }

        if (text.startsWith("//")) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다. '//'와 '\\n' 사이에 구분자를 정의해야 합니다.");
        }

        return text.split("[,:]", -1);
    }

    private static int sumNumbers(String[] numbers) {
        // 1. 파싱
        List<Integer> parsedNumbers = Arrays.stream(numbers)
                .map(Application::parseNumber)
                .collect(Collectors.toList());

        // 2. 음수 검사
        checkNegative(parsedNumbers);

        // 3. 합계
        return parsedNumbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    private static int parseNumber(String s) {
        if (s.isEmpty()) {
            throw new IllegalArgumentException("입력값에 빈 문자열이 포함되어 있거나 구분자로 끝납니다.");
        }
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("문자열에 숫자가 아닌 값이 포함되어 있습니다: \"" + s + "\"");
        }
    }

    private static void checkNegative(List<Integer> numbers) {
        List<Integer> negatives = numbers.stream()
                .filter(n -> n < 0)
                .toList();

        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + negatives);
        }
    }
}