package calculator;

public final class StringCalculator {

    private StringCalculator() {}

    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        if (!input.contains(",") && !input.contains(":")) {
            return Integer.parseInt(input);
        }

        String delimiterRegex = "[,:]";
        String[] tokens = input.split(delimiterRegex);
        int sum = 0;
        for (String token : tokens) {
            sum += Integer.parseInt(token);
        }
        return sum;
    }
}
