package calculator;

public class Calculator {

    public static int add(int[] nums) {
        int sum = 0;
        try {
            for (int num : nums) {
                sum = Math.addExact(sum, num);
            }
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("더하기 결과가 범위를 초과했습니다.");
        }
        return sum;
    }
}
