package calculator;

public class StringCalculator {
    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        
        // 이스케이프된 개행 문자를 실제 개행으로 정규화
        input = normalizeInput(input);
        
        String delimiter = "[,:]";
        String numbersString = input;
        
        if (input.startsWith("//")) {
            int delimiterEndIndex = input.indexOf("\n");
            
            if (delimiterEndIndex == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }
            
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
    
    private String normalizeInput(String input) {
        return input.replace("\\n", "\n");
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