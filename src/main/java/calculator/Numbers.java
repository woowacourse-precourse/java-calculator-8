package calculator;

import java.util.ArrayList;
import java.util.List;

public class Numbers {
    private final List<Integer> values;
    
    public Numbers(String[] tokens) {
        this.values = parseAndValidate(tokens);
    }
    
    private List<Integer> parseAndValidate(String[] tokens) {
        List<Integer> numbers = new ArrayList<>();
        
        for (String token : tokens) {
            String trimmed = token.trim();
            
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("연속된 구분자가 있거나 시작/끝에 구분자가 있습니다.");
            }
            
            try {
                int number = Integer.parseInt(trimmed);
                if (number <= 0) {
                    throw new IllegalArgumentException("양수만 입력 가능합니다.");
                }
                numbers.add(number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
            }
        }
        
        return numbers;
    }
    
    public long sum() {
        long sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum;
    }
}

