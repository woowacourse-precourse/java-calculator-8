package calculator;


import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        System.out.print("input : ");
        String input = Console.readLine();

        input = input.replace("\\n", "\n");

        try {
            int result = calculate(input);
            System.out.println("result : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("error : " + e.getMessage());
            throw e;
        }
    }

    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] numbers = splitByDelimiter(input);
        return sum(numbers);
    }


    public static String[] splitByDelimiter(String input) {
        String delimiter = "[,:]";
        String numberString = input;

        // 커스텀 구분자 확인
        if (input.startsWith("//")) {
            Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(input);
            if (matcher.find()) {
                String customDelimiter = matcher.group(1);
                // 커스텀 구분자와 기본 구분자를 모두 사용
                delimiter = "[,:" + Pattern.quote(customDelimiter) + "]";
                numberString = matcher.group(2);
            } else {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }
        }

        return numberString.split(delimiter);
    }

    private static int sum(String[] tokens) {
        int sum = 0;
        for (String token : tokens) {
            if (!token.isEmpty()) {
                try {
                    int number = Integer.parseInt(token.trim());
                    if (number < 0) {
                        throw new IllegalArgumentException("not allow negative: " + number);
                    }
                    sum += number;
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("\n" +
                            "Contains non-numeric values: " + token);
                }
            }
        }
        return sum;
    }

}
