package calculator;

public class StringCalculator {

    public int calculate(String input) {
        if (input == null || input.isEmpty())
            return 0;

        String[] numbers = splitNumbers(input);

        return sum(numbers);
    }

    private String[] splitNumbers(String input) {
        return input.split("[,:]");
    }

    private int sum(String[] numbers) {
        int total = 0;
        for (String number : numbers)
            total += Integer.parseInt(number.trim());
        return total;
    }
}
