package calculator;

import java.util.ArrayList;
import java.util.List;

public class InputParser {
    public static List<Integer> parse(String input) {
        if (input == null || input.isEmpty()) {
            return List.of(0);
        }
        
        List<Integer> result = new ArrayList<>();
        try {
            if (input.startsWith("//")) {
                // 커스텀 구분자 처리
                String[] parts = input.split("\\\\n");
                String customDelimiter = parts[0].substring(2);
                String[] customNumbers = parts[1].split(customDelimiter);
                for (String number : customNumbers) {
                    result.add(Integer.parseInt(number));
                }
            } else {
                // 기본 구분자 처리
                String[] numbers = input.split("[,;]");
                for (String number : numbers) {
                    result.add(Integer.parseInt(number));
                }
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
        return result;
    }
}
