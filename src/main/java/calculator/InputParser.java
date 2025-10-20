package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class InputParser {

    private static final String DEFAULT_DELIMITER_REGEX = "[,:]";

    public List<String> parseTokens(String raw) {
        String input = normalize(raw);

        if (input.startsWith("//")) {
            int nl = input.indexOf('\n');
            if (nl <= 2) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }
            String header = input.substring(2, nl);
            if (header.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
            }
            String customRegex = Pattern.quote(header);
            String body = input.substring(nl + 1);
            return split(body, customRegex);
        }

        return split(input, DEFAULT_DELIMITER_REGEX);
    }

    private String normalize(String s) {
        return s.replace("\\n", "\n");
    }

    private List<String> split(String text, String delimiterRegex) {
        String[] arr = text.split(delimiterRegex, -1);
        List<String> list = new ArrayList<>(arr.length);
        for (String a : arr) list.add(a);
        return list;
    }
}
