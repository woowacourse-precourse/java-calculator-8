package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

class Parser {
    private static final String DEFAULT_CLASS = ",:"; // 기본 구분자
    private static final char NEWLINE = '\n';

    List<String> parse(String input) {
        if (input != null && input.startsWith("//")) {
            int nl = input.indexOf(NEWLINE);
            if (nl < 0) throw new IllegalArgumentException();

            String delimiterPart = input.substring(2, nl);
            if (delimiterPart.length() != 1) throw new IllegalArgumentException();

            char custom = delimiterPart.charAt(0);
            if (Character.isISOControl(custom)) throw new IllegalArgumentException();

            String body = input.substring(nl + 1);
            if (body.isEmpty()) throw new IllegalArgumentException();

            String regex = "(?:[" + DEFAULT_CLASS + "]|" + Pattern.quote(String.valueOf(custom)) + ")";
            return Arrays.asList(body.split(regex, -1));
        }

        return Arrays.asList(input.split("[" + DEFAULT_CLASS + "]", -1));
    }
}