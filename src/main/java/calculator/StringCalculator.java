package calculator;

public class StringCalculator {
    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        
        // 쉼표와 콜론으로 분리
        String[] numbers = input.split("[,:]");
        int sum = 0;
        
        for (String number : numbers) {
            sum += Integer.parseInt(number.trim());
        }
        
        return sum;
    }
}