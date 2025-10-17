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
                try {
                    intNumbers[i] = Integer.parseInt(numbers[i]);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("입력은 int 범위를 초과할 수 없습니다.");
                }
            }
        }
        return intNumbers;
    }

    private int sum(int[] intNumbers) {
        int sum = 0;
        for (int number : intNumbers) {
            try{
                sum = Math.addExact(sum, number);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("합계가 int 범위를 초과하였습니다.");
            }
        }
        return sum;
    }
}
