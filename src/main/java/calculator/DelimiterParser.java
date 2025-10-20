package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DelimiterParser {
    private static final List<String> DEFAULT_DELIMITERS = List.of(",", ":");

    public Map.Entry<List<String>, String> parse(String input) {
        if (input == null || input.isEmpty()) {
            return Map.entry(DEFAULT_DELIMITERS, "");
        }

        input = input.replace("\\n", "\n");

        if (input.startsWith("//")) {
            int endIndex = input.indexOf("\n");
            if (endIndex == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }

            String customDelimiter = input.substring(2, endIndex);

            if (customDelimiter.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 한 글자여야 합니다.");
            }

            List<String> delimiters = new ArrayList<>(DEFAULT_DELIMITERS);
            delimiters.add(customDelimiter);

            String numbers = input.substring(endIndex + 1);
            return Map.entry(delimiters, numbers);
        }

        return Map.entry(DEFAULT_DELIMITERS, input);
    }
}
