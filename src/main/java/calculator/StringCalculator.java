package calculator;

public class StringCalculator {

    static int add(String input) {
        if (input == null || input.isEmpty()) return 0;

        // 이번 단위: 쉼표만 처리
        String[] tokens = input.split(",");
        int sum = 0;
        for (String t : tokens) {
            sum += Integer.parseInt(t);
        }
        return sum;
    }
}


