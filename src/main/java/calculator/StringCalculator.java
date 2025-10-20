package calculator;

public class StringCalculator {
    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        
        String delimiter = "[,:]";
        String numbersString = input;
        
        // 커스텀 구분자 처리
        if (input.startsWith("//")) {
            int delimiterEndIndex = input.indexOf("\n");
            delimiter = input.substring(2, delimiterEndIndex);
            numbersString = input.substring(delimiterEndIndex + 1);
        }
        
        String[] numbers = numbersString.split(delimiter);
        int sum = 0;
        
        for (String number : numbers) {
            sum += Integer.parseInt(number.trim());
        }
        
        return sum;
    }
}