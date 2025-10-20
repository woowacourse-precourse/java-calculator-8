package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {

    public static String findCustomDelimiter(String input) {
        Matcher matcher = Pattern.compile("//(.*?)\\\\n").matcher(input);

        if (matcher.find()) {
            return matcher.group(1);
        }
        return "";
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


}
