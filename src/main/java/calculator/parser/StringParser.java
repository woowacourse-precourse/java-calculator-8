package calculator.parser;


import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringParser {
    private static final String DEFAULT_DELIMITER = ",:";

    public static List<Integer> parse(String input) {
        String delimiter = DEFAULT_DELIMITER;
        String numbers = input;

        if (input.length() == 0) {
            return new ArrayList<>(List.of(0));
        }

        // 커스텀 구분자 처리
        if (input.startsWith("//")) {
            input = input.replace("\\n", "\n");
            Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(input);
            if (matcher.find()) {
                delimiter = DEFAULT_DELIMITER + matcher.group(1);
                numbers = matcher.group(2);
            }
        }

        ArrayList<Integer> array = new ArrayList<>();
        String[] tokens = numbers.split("[" + delimiter + "]");

        for (String token : tokens) {
            int number = convertPositiveInt(token);
            array.add(number);
        }

        System.out.println(array);
        return array;
    }

    private static int convertPositiveInt(String token) {
        try {
            int num = Integer.parseInt(token);
            if (num < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + token);
            }
            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 숫자 형식입니다: " + token);
        }
    }
}
