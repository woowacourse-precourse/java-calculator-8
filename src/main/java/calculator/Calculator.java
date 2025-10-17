package calculator;

public class Calculator {

    public int calculateSum(String[] numberStrings) {
        int sum = 0;
        for (String number : numberStrings) {
            int value = Integer.parseInt(number.trim());

            if (value < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
            }

            sum += value;
        }
        return sum;
    }
}
