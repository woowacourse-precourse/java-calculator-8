package calculator;


public class StringCalculator {
    private final TextParser parser = new TextParser();

    public int calculate(String inputText) {
        int [] numbers = parser.parseNumbers(inputText);
        int results = getSum(numbers);

        return results;
    }

    private int getSum(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            sum += number;
        }
        return sum;
    }
}
