package calculator;

public class Calculator {

    // 배열을 받아 합계를 반환하는 메서드
    public int sum(int[] arr) {
        if (arr == null) {
            return 0;
        }

        int sum = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }

        return sum;
    }
}