package calculator.parser;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DelimiterParser {
    private static Set<Character> DELIMS = new HashSet<>();

    static {
        DELIMS.add(',');
        DELIMS.add(':');
    }

    public List<String> split(String input) {
        if (input == null || input.trim().isEmpty()) {
            return Collections.emptyList();
        }

        List<String> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (containDelimiter(c)) {
                tokens.add(sb.toString().trim());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }
        tokens.add(sb.toString().trim());
        System.out.println(tokens);
        return tokens;
    }

    private boolean containDelimiter(char c) {
        return DELIMS.contains(c);
    }
}
