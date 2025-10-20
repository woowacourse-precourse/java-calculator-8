package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String input = inputLine();
        String customDelimiter = findCustomDelimiter(input);

        int[] numbers = splitToNumbers(input, customDelimiter);
        outputLine(calculate(numbers));
    }

    public static String inputLine() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        return readLine();
    }

    public static int[] splitToNumbers(String input, String delimiter) {
        String regex = "[,:]";

        if (delimiter != null && !delimiter.isEmpty()) {
            regex += "|" + Pattern.quote(delimiter);
        }

        input = input.replaceAll("//.*?\\\\n", "");
        String[] inputNumbers = input.split(regex);
        int[] numbers = new int[inputNumbers.length];
        for (int i = 0; i < numbers.length; i++) {
            try {
                numbers[i] = Integer.parseInt(inputNumbers[i]);
                if (numbers[i] < 0) {
                    throw new IllegalArgumentException("잘못된 입력입니다.");
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }
        }
        return numbers;
    }

    public static String findCustomDelimiter(String input) {
        Matcher matcher = Pattern.compile("//(.*?)\\\\n").matcher(input);

        if (matcher.find()) {
            return matcher.group(1);
        }
        return "";
    }

    public static int calculate(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

    public static void outputLine(int sum) {
        System.out.println("결과 : " + sum);
    }
}
