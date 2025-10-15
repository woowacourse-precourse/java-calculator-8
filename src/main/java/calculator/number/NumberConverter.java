package calculator.number;

import java.util.ArrayList;
import java.util.List;

public final class NumberConverter {
    private NumberConverter() {
    }

    public static List<Integer> toIntList(List<String> tokens) {
        List<Integer> nums = new ArrayList<>();
        for (String token : tokens) {
            token = token.trim();
            if (token.isEmpty()) {
                nums.add(0);
                continue;
            }
            try {
                nums.add(Integer.parseInt(token));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 토큰: " + token + "이 포함되어 있습니다.");
            }
        }

        return nums;
    }
}
