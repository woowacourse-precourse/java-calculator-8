package calculator;

import java.util.List;

public class InputParser {
    public static List<Integer> parse(String input) {
        if (input == null || input.isEmpty()) {
            return List.of(0);
        }
        return List.of(1); // 임시
    }
}
