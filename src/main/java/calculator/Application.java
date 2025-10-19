package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;

public class Application {
    public static void main(String[] args) {
        String input = readInput();
        validateInput(input);
    }
    
    private static String readInput() {
        try {
            return Console.readLine();
        } catch (NoSuchElementException e) {
            return "";
        }
    }
    
    private static void validateInput(String input) {
        if (input == null || input.isEmpty()) {
            return;
        }
        
        input = input.trim();
        
        if (input.isEmpty()) {
            return;
        }
        
        String[] tokens = input.split("[,:]", -1);
        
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
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
            }
        }
    }
}
