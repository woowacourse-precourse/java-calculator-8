package calculator;

public class StringCalculator {

    static int add(String input) {
        if (input == null || input.isEmpty()) return 0;

        // 콤마와 콜론 모두 구분자로 처리
        String[] tokens = input.split("[,:]");
        int sum = 0;
        for (String t : tokens) {
            sum += Integer.parseInt(t);
        }
        return sum;
    }
}


