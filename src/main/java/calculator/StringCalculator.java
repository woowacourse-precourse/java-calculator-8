package calculator;

public class StringCalculator {

    public int calculate(String input) {
        if (input == null || input.isEmpty())
            return 0;

        String[] numbers = splitNumbers(input);

        return 0;
    }

    private String[] splitNumbers(String input) {
        return input.split("[,:]");
    }
}
