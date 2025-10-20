package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class StringCalculator {

    public static int add(String input) {
        if (input == null || input.isBlank()) return 0;

        ParseResult pr = parse(input);

        String regex = joinAsRegex(pr.delimiters());
        String[] tokens = pr.numbers().split(regex, -1);

        int sum = 0;
        for (String token : tokens) {
            sum += parsePositiveInt(token);
        }
        return sum;
    }

    private static ParseResult parse(String input) {
        List<String> delimiters = new ArrayList<>(List.of(",", ":"));
        String numbers = input;

        if (input.startsWith("//")) {
            int idx = input.indexOf("\\n");
            if (idx < 0) {
                throw new IllegalArgumentException("커스텀 구분자 형식 오류(\\n 필요)");
            }

            String custom = input.substring(2, idx);
            if (custom.isEmpty()) {
                throw new IllegalArgumentException("구분자 비어 있음");
            }

            delimiters.add(custom);
            numbers = input.substring(idx + 2);
        }

        return new ParseResult(delimiters, numbers);
    }

    private static String joinAsRegex(List<String> delimiters) {
        List<String> q = new ArrayList<>(delimiters.size());
        delimiters.forEach(s -> q.add(Pattern.quote(s)));

        return String.join("|", q);
    }

    private static int parsePositiveInt(String token) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException("형식 오류");
        }

        if (!token.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("숫자가 아닌 값 포함: " + token);
        }

        int n = Integer.parseInt(token);
        if (n <= 0) {
            throw new IllegalArgumentException("양수(>0)만 허용: " + n);
        }

        return n;
    }

    private record ParseResult(List<String> delimiters, String numbers) {}
}
