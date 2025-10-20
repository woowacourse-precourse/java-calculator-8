package calculator.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class StringParser {
    private static final List<String> DEFAULT_DELIMITER = List.of(",", ":");
    List<String> delimiters = new ArrayList<>(DEFAULT_DELIMITER);

    public int[] parse(String input) {
        // 커스텀 구분자 처리
        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n");
            String customDelimiter = input.substring(2, newlineIndex);
            delimiters.add(customDelimiter);
            input = input.substring(newlineIndex + 2); // 숫자 부분만 남김
        }

        // 정규식 조합
        String regex = String.join("|", escapeRegex(delimiters));

        String[] tokens = input.split(regex);
        int[] numbers = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            numbers[i] = Integer.parseInt(tokens[i]);
        }
        return numbers;
    }

    // 정규식에서 특수문자를 처리하기 위한 함수
    private List<String> escapeRegex(List<String> delimiters) {
        List<String> escaped = new ArrayList<>();
        for (String d : delimiters) {
            escaped.add(Pattern.quote(d));
        }
        return escaped;
    }
}