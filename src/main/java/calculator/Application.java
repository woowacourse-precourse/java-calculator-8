package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class Application {
    
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        final String input = Console.readLine();

        final List<Integer> numbers = new ArrayList<>();

        if (input.isBlank()) {
            numbers.add(0);
        }

        if (input.startsWith("//")) {
            final String[] splitByLine = input.split("n");
            final String partOfSeparator = splitByLine[0];
            final String partOfNumber = splitByLine[1];

            final String customSeparator = partOfSeparator.substring(2, 3);
            final String[] split = partOfNumber.split(customSeparator);
            addNumbers(split, numbers);
        }

        if (input.contains(",")) {
            String[] splitByComma = input.split(",");

            for (final String str : splitByComma) {
                if (str.contains(":")) {
                    String[] splitByColon = str.split(":");
                    addNumbers(splitByColon, numbers);
                }
            }

            addNumbers(splitByComma, numbers);
        }

        final int sum = numbers.stream().mapToInt(i -> i).sum();
        System.out.println("결과 : " + sum);
    }

    private static void addNumbers(final String[] split, final List<Integer> numbers) {
        for (final String number : split) {
            int parsedNumber = Integer.parseInt(number);
            checkNegativeNumber(parsedNumber);
            numbers.add(parsedNumber);
        }
    }

    private static void checkNegativeNumber(final int parsedNumber) {
        if (parsedNumber < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
    }
}
