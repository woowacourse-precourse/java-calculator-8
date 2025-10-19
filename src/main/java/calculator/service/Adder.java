package calculator.service;

/**
 * 더하기 연산을 담당한다.
 * */
public class Adder {

    private Adder() {}

    /**
     * 숫자 배열을 받아 더한 결과를 반환한다.
     *
     * @param numbers 숫자 배열
     * @return 덧셈 연산 결과
     * */
    public static int add(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        return sum;
    }
}
