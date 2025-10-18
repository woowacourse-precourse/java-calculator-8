package calculator;

public class StringCalculator {

    public int add(String input) {

        if (input == null || input.isBlank()) {
            return 0;
        }

        String[] numbers = input.split("[,:]");

        int sum = 0;
        for (String numberStr : numbers) {
            sum += Integer.parseInt(numberStr);
        }

        return sum;
    }
}
