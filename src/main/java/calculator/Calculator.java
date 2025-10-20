package calculator;

public class Calculator {

    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 2단계: 기본 구분자 처리
        String[] numbers = input.split("[,:]");
        return sum(numbers);
    }

    // 2단계: 합계 로직을 별도 메서드로 분리 (리팩토링)
    private int sum(String[] numbers) {
        int totalSum = 0;
        for (String numberStr : numbers) {
            // 예외처리 추가 예정
            totalSum += Integer.parseInt(numberStr);
        }
        return totalSum;
    }
}
