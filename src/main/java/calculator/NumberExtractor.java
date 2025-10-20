package calculator;

import java.util.ArrayList;
import java.util.List;

public class NumberExtractor {
    public List<Integer> splitToNumbers(String input, List<String> delimiters) {
        List<Integer> numbers = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean previousIsDelimiter = false;

        input = input.replace("\\n", "\n");

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (Character.isWhitespace(c)) {
                throw new IllegalArgumentException("공백은 허용되지 않습니다.");
            }

            if (isDelimiter(c, delimiters)) {
                if (previousIsDelimiter && i != 0) {
                    throw new IllegalArgumentException("구분자가 연속으로 사용되었습니다.");
                }

                addCurrentNumber(numbers, current);
                current.setLength(0);
                previousIsDelimiter = true;
                continue;
            }

            if (Character.isDigit(c)) {
                current.append(c);
                previousIsDelimiter = false;
                continue;
            }

            throw new IllegalArgumentException("유효하지 않은 문자가 포함되었습니다: " + c);
        }

        addCurrentNumber(numbers, current);
        return numbers;
    }

    private boolean isDelimiter(char c, List<String> delimiters) {
        for (String d : delimiters) {
            if (d.charAt(0) == c) {
                return true;
            }
        }
        return false;
    }

    private void addCurrentNumber(List<Integer> numbers, StringBuilder current) {
        if (!current.isEmpty()) {
            numbers.add(Integer.parseInt(current.toString()));
        }
    }
}
