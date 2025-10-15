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
            nums.add(isNaturalNumber(isNumber(token)));
        }

        return nums;
    }


    public static int isNumber(String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 토큰: " + token + "이 포함되어 있습니다.");
        }
    }

    public static int isNaturalNumber(int num) {
        if (num <= 0) {
            throw new IllegalArgumentException("양수가 아닌 수:" + num + "가 포함되었습니다.");
        }
        return num;
    }
}
