package calculator;

import java.util.regex.Pattern;

public class Calculator {
    public int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        input = input.replace("\\n", "\n");

        String defaultSeparator = "[,:]";

        if (input.startsWith("//")) {
            int customSeparator = input.indexOf("\n");
            if (customSeparator < 0) {
                throw new IllegalArgumentException("입력한 형식이 맞지 않습니다.");
            }

            String header = input.substring(2, customSeparator);
            if (header.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 한글자이어야 합니다.");
            }

            String custom = Pattern.quote(header);

            defaultSeparator = defaultSeparator + "|" + custom;

            input = input.substring(customSeparator + 1);
        }

        return getSum(input, defaultSeparator);
    }

    private static int getSum(String input, String defaultSeparator) {
        String[] tokens = input.split(defaultSeparator, -1);
        int sum = 0;
        for (String t : tokens) {
            if (t.isEmpty()) {
                throw new IllegalArgumentException("잘못 입력했습니다.(구분자 사이에 비어있는 값은 존재할 수 없습니다.)");
            }

            String token = t.trim();
            if (!token.matches("-?\\d+")) {
                throw new IllegalArgumentException("정수만 입력할 수 있습니다.");
            }
            int value = Integer.parseInt(token);
            if (value < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            sum += value;
        }
        return sum;
    }
}
