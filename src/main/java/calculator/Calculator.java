package calculator;

public class Calculator {
    private static final String DEFAULT_DELIMITER = "[,:]";

    public void run(String input) {
        String[] numbers = input.split(DEFAULT_DELIMITER);
        int[] intNumbers = convertToIntArray(numbers);
    }

    private int[] convertToIntArray(String[] numbers) {
        int[] intNumbers = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            if (!numbers[i].isEmpty()) {
                intNumbers[i] = Integer.parseInt(numbers[i]);
            }
        }
        return intNumbers;
    }
}
