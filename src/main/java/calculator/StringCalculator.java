package calculator;

public class StringCalculator {

    public static int add(String input) {

        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = ",|:";
        String numbers = input;


        if (input.startsWith("//")) {
            int delimiterIndex = input.indexOf("\n");

            if (delimiterIndex == -1) {
                delimiterIndex = input.indexOf("\\n");
            }

            if (delimiterIndex == -1) {
                return 0;
            }

            delimiter = input.substring(2, delimiterIndex);
            numbers = input.substring(delimiterIndex + (input.charAt(delimiterIndex) == '\\' ? 2 : 1));
        }

        String[] tokens = numbers.split(delimiter);

        int sum = 0;
        for (String token : tokens) {
            sum += Integer.parseInt(token.trim());
        }

        return sum;
    }
}
