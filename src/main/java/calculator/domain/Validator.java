package calculator.domain;

import java.util.ArrayList;
import java.util.List;

final class Validator {
    private Validator() {}

    static void validateNoEmptyToken(List<String> tokens) {
        for (String t : tokens) {
            if (t.isEmpty()) {
                throw new IllegalArgumentException("잘못된 입력입니다");
            }
        }
    }

    static List<Integer> parseIntegers(List<String> tokens) {
        List<Integer> out = new ArrayList<>(tokens.size());
        for (String t : tokens) {
            try {
                out.add(Integer.parseInt(t));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("잘못된 입력입니다");
            }
        }
        return out;
    }

    static void validateNoNegative(List<Integer> values) {
        for (int v : values) {
            if (v < 0) {
                throw new IllegalArgumentException("잘못된 입력입니다");
            }
        }
    }
}
