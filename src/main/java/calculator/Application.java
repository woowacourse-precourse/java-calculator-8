package calculator;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        try {
            int result = add(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            throw e; // 테스트에서 예외 검증하므로 직접 종료하지 않음
        }
    }

    private static final String DEFAULT_DELIMITER = ",|:";
    private static final Pattern CUSTOM_PATTERN = Pattern.compile("^//(.+)\\\\n(.*)$");

    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String numbers = input;
        String delimiterPattern = DEFAULT_DELIMITER;

        Matcher matcher = CUSTOM_PATTERN.matcher(input);
        if (matcher.matches()) {
            String customDelimiter = matcher.group(1);
            numbers = matcher.group(2);
            delimiterPattern = DEFAULT_DELIMITER + "|" + Pattern.quote(customDelimiter);
        }

        String[] tokens = numbers.split(delimiterPattern);
        int sum = 0;

        for (String token : tokens) {
            token = token.trim();
            if (token.isEmpty()) continue;

            if (!token.matches("-?\\d+")) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
            }

            int number = Integer.parseInt(token);
            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
            }

            sum += number;
        }

        return sum;
    }
}
