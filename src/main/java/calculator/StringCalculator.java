package calculator;

public class StringCalculator {
    private final DelimiterParser delimiterParser;
    
    public StringCalculator() {
        this.delimiterParser = new DelimiterParser();
    }
    
    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        
        String[] numberStrings = delimiterParser.parse(input);
        return sum(numberStrings);
    }
    
    private int sum(String[] numberStrings) {
        int total = 0;
        for (String str : numberStrings) {
            total += parseAndValidate(str);
        }
        return total;
    }
    
    private int parseAndValidate(String numberString) {
        try {
            int number = Integer.parseInt(numberString.trim());
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값입니다: " + numberString);
        }
    }
}