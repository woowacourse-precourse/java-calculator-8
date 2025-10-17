package calculator.util;

public class CalculatorUtil {

    public int sum(Integer[] numbers) {
        int sum = 0;
        for (Integer number : numbers) {
            sum += number;
        }
        return sum;
    }
}
