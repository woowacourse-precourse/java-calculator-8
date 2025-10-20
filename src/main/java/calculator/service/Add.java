package calculator.service;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Add {
    private static final Pattern DEFAULT = Pattern.compile("[,:]");
    public int add(String input) {
        if (input == null) {
            return 0;
        }
        String s = input.trim();
        if (s.isEmpty()) {
            return 0;
        }
        Parsed parsed = parseDelimiter(s);
        List<String> tokens = split(parsed.body,parsed.pattern);
        List<Integer> nums = toIntegers(tokens);

        return sum(nums); //
    }
    private List<String> split(String body, Pattern p) {
        if (body.isEmpty()) {
            return List.of();
        }
        String[] parts = p.split(body, -1);
        return Arrays.asList(parts);
    }
    // 상수 변환
    private List<Integer> toIntegers(List<String> tokens) {
        return tokens.stream()
            .map(String::trim)
            .filter(t -> !t.isEmpty())
            .map(Integer::parseInt)
            .toList();
    }
    private int sum(List<Integer> nums) {
        int result = 0;
        for (int n : nums) {
            result += n;
        }
        return result;
    }

    private Parsed parseDelimiter(String s) {
        if (!s.startsWith("//")) {
            return new Parsed(s, DEFAULT);
        }
        int nl = s.indexOf('\n');
        if (nl >= 0) {
            String header = s.substring(2, nl);
            Pattern p = Pattern.compile(Pattern.quote(header));
            String body = s.substring(nl + 1);
            return new Parsed(body, p);
        }
        int end = s.indexOf("\\n");
        if (end >= 0) {
            String header = s.substring(2, end);
            Pattern p = Pattern.compile(Pattern.quote(header));
            String body = s.substring(end + 2);
            return new Parsed(body, p);
        }
        throw new IllegalArgumentException("커스텀 구분자 형식 오류");
    }

    private static final class Parsed {
        final String body;
        final Pattern pattern;
        Parsed(String body, Pattern pattern) {
            this.body = body;
            this.pattern = pattern;
        }
    }
}


