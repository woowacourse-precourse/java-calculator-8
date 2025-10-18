package calculator.model;

public class StringCalculator {

    public int add(String input) {
        if (input == null || input.isEmpty())
            return 0;

        String seperator = "[,:]";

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
