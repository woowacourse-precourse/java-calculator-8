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
                throw new IllegalArgumentException();
            }

            String header = input.substring(2, customSeparator);
            if (header.length() != 1) {
                throw new IllegalArgumentException();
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
                throw new IllegalArgumentException();
            }

            String token = t.trim();
            if (!token.matches("\\d+")) {
                throw new IllegalArgumentException();
            }

            int value;
            try {
                value = Integer.parseInt(token);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException();
            }

            if (value < 0) {
                throw new IllegalArgumentException();
            }
            sum+=value;
        }
        return sum;
    }
}
