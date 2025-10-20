package calculator;

public class Calculator {

    public int sum(int[] numbers) {
        if (numbers.length == 0) {
            return 0;
        }

        int sum = 0;
        for (int number : numbers) {
          sum += number;
        }

        return sum;
    }
}
