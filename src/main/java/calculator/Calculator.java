package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Calculator {
    public int add(String input) {

        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] numbers = splitNumbers(input);
        int sum = 0;

        for (String num : numbers) {
            int number = isValidateNumber(num);
            sum += number;
        }

        return sum;
    }


    private String[] splitNumbers(String input) {

        List<String> delimiters = new ArrayList<>(List.of(",", ":"));

        while (input.startsWith("//")) {
            int endCustomIndex = input.indexOf("\\n");

            if (endCustomIndex == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.(\\n 없음)");
            }

            String customDelimiter = input.substring(2, endCustomIndex);

            if (customDelimiter.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자가 없습니다.");
            }

            if (customDelimiter.matches(".*\\d.*")) {
                throw new IllegalArgumentException("커스텀 구분자에 숫자를 포함할 수 없습니다: " + customDelimiter);
            }


            delimiters.add(customDelimiter);

            input = input.substring(endCustomIndex + 2);

        }

        List<String> tokens = new ArrayList<>();
        tokens.add(input);

        for (String delimiter : delimiters) {
            List<String> temp = new ArrayList<>();
            for (String token : tokens) {
                temp.addAll(Arrays.asList(token.split(Pattern.quote(delimiter))));
            }
            tokens = temp;
        }

        return tokens.toArray(new String[0]);
    }


    private int isValidateNumber(String num) {
        if (num.isEmpty()) {
            throw new IllegalArgumentException("빈 값이 포함되어 있습니다.");
        }

        try {
            int number = Integer.parseInt(num);
            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + num);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + num);
        }
    }

}
