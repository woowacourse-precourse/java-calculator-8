package calculator;

public class Calculator {
    public static int calculate(String input) {
        if (input.isEmpty()) {
            return 0;
        }
        String[] numbers = StringParser.split(input);
        int sum = 0;
        for (String number : numbers) {
            int num = Integer.parseInt(number);
            if (num < 0) {
                throw new IllegalArgumentException("음수 입력");
            }
            sum += num;
        }
        return sum;
    }
}
