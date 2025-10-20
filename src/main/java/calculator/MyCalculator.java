package calculator;

public class MyCalculator {
    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        String delimiter = ",|:";
        String numbers = input;

        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\n");
            if (newlineIndex == -1) {
                throw new IllegalArgumentException("잘못된 구분자 형식입니다.");
            }

            delimiter = input.substring(2, newlineIndex);
            delimiter = java.util.regex.Pattern.quote(delimiter);

            numbers = input.substring(newlineIndex + 1);
        }

        String delimRegex = delimiter + "|,|:";

        String[] tokens = numbers.split(delimRegex, -1);

        int sum = 0;
        for (String token : tokens) {
            if (token.isBlank()) continue;

            if (!token.matches("-?\\d+")) {
                throw new IllegalArgumentException("숫자가 아닙니다: " + token);
            }

            int num = Integer.parseInt(token);
            if (num < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
            }
            sum += num;
        }
        return sum;
    }
}