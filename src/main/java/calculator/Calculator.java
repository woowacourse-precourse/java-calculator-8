package calculator;

public class Calculator {

    public static int add(int[] nums) {

        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum;

    }
}
