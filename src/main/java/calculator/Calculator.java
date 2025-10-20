package calculator;

public class Calculator {

    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = "[,:]";
        String numbers = input;

        input = input.replace("\\n", "\n");

        if (input.startsWith("//")) {
            int delimiterIndex = input.indexOf("\n");

            delimiter = input.substring(2, delimiterIndex);
            numbers = input.substring(delimiterIndex + 1);
        }

        String[] tokens = numbers.split(delimiter);
        int sum = 0;

        for (String token : tokens) {
            int number = parseValidatedNumber(token);
            sum += number;
        }

        return sum;
    }

    private static int parseValidatedNumber(String token) {
        try {
            int number = Integer.parseInt(token);

            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }

            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 입력값입니다.");
        }
    }

}
