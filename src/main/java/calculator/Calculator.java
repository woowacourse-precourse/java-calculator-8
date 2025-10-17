package calculator;

public class Calculator {
    private static final String DEFAULT_DELIMITER = "[,:]";

    public int run(String input) {
        Validator.validateCorrectInput(input);
        String[] numbers = input.split(DEFAULT_DELIMITER);
        Validator.validateNumberFormat(numbers);
        return sum(parse(numbers));
    }

    private int[] parse(String[] numbers) {
        int[] intNumbers = new int[numbers.length]; //int[] 생성 시 자동으로 0 초기화
        for (int i = 0; i < numbers.length; i++) {
            if (!numbers[i].isEmpty()) {
                intNumbers[i] = Integer.parseInt(numbers[i]);
            }
        }
        return intNumbers;
    }

    private int sum(int[] intNumbers) {
        int sum = 0;
        for (int number : intNumbers) {
            sum += number;
        }
        return sum;
    }
}
