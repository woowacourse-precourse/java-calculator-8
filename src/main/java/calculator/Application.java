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
        
        String[] tokens = splitByDelimiter(input);
        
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

    private static String[] splitByDelimiter(String input) {
        if (input == null || input.isEmpty()) {
            return new String[0];
        }

        input = input.trim();

        if (input.isEmpty()) {
            return new String[0];
        }

        String delimiter = "[,:]";
        String numbersPart = input;

        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n");
            int newlineLength = 2;
            if (newlineIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
            }

            String customDelimiter = input.substring(2, newlineIndex);
            if (customDelimiter.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
            }
            if (customDelimiter.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 한 글자만 가능합니다.");
            }

            delimiter = java.util.regex.Pattern.quote(customDelimiter);
            numbersPart = input.substring(newlineIndex + newlineLength);

            if (numbersPart.startsWith("//")) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 중복되었습니다.");
            }
        }

        return numbersPart.split(delimiter, -1);
    }
}
