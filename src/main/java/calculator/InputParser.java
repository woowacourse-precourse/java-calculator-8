package calculator;

import java.util.ArrayList;
import java.util.List;

public class InputParser {
    public static List<Integer> parse(String input) {
        if (input == null || input.isEmpty()) {
            return List.of(0);
        }
        
        List<Integer> result = new ArrayList<>();
        
        if (input.startsWith("//")) {
            // 커스텀 구분자 처리
        }
        else {
            // 기본 구분자 처리
            String[] numbers = input.split("[,;]");
            for (String number : numbers) {
                result.add(Integer.parseInt(number));
            }
        }
        return result; // 임시
    }
}
