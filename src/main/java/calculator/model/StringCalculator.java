package calculator.model;

public class StringCalculator {

    public int add(String input) {
        if (input == null || input.isEmpty())
            return 0;

        input = input.replace("\\n", "\n");

        String seperator = "[,:]";

        if (input.startsWith("//")) {
            int seperatorIndex = input.indexOf("\n");
            seperator = input.substring(2, seperatorIndex);
            input = input.substring(seperatorIndex + 1);
        }

        String[] numbers = input.split(seperator);
        int sum = 0;
        for (String number : numbers) {
            if (!number.isEmpty()) {
                int value = Integer.parseInt(number);
                sum += value;
            }
        }
        return sum;
    }
}
