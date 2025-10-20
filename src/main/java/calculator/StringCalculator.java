package calculator;

public class StringCalculator {
    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        
        String delimiter = "[,:]";
        String numbersString = input;
        
        if (input.startsWith("//")) {
            int delimiterEndIndex = input.indexOf("\n");
            delimiter = input.substring(2, delimiterEndIndex);
            numbersString = input.substring(delimiterEndIndex + 1);
        }
        
        String[] numbers = numbersString.split(delimiter);
        int sum = 0;
        
        for (String number : numbers) {
            int num = parseNumber(number.trim());
            validatePositive(num);
            sum += num;
        }
        
        return sum;
    }
    
    private int parseNumber(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 입력되었습니다: " + number);
        }
    }
    
    private void validatePositive(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
        }
    }
}