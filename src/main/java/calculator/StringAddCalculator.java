package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringAddCalculator {
    private static final String DEFAULT_DELIMS = ",|:";
    // 실제 개행문자(\n) 또는 백슬래시+n(\\n) 모두 인식
    private static final String CUSTOM_REGEX = "//(.)(\\\\n|\n)(.*)";

    private StringAddCalculator() {
    }

    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        SplitResult split = split(input);
        List<Integer> numbers = parseToPositiveInts(split.tokens);
        return sum(numbers);
    }

    private static SplitResult split(String input) {
        Pattern pattern = Pattern.compile(CUSTOM_REGEX);
        Matcher m = pattern.matcher(input);

        if (m.find()) {
            String custom = m.group(1);
            String body = m.group(3);  // 그룹 3이 본문!
            String delims = DEFAULT_DELIMS + "|" + Pattern.quote(custom);
            String[] tokens = body.split(delims);
            return new SplitResult(tokens, true);
        }

        String[] tokens = input.split(DEFAULT_DELIMS);
        return new SplitResult(tokens, false);
    }

    private static List<Integer> parseToPositiveInts(String[] tokens) {
        List<Integer> list = new ArrayList<>();
        for (String token : tokens) {
            String trimmed = token.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            int n;
            try {
                n = Integer.parseInt(trimmed);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException();
            }

            if (n < 0) {
                throw new IllegalArgumentException();
            }
            list.add(n);
        }
        return list;
    }

    private static int sum(List<Integer> numbers) {
        int acc = 0;
        for (int n : numbers) {
            acc += n;
        }
        return acc;
    }

    private static class SplitResult {
        final String[] tokens;
        final boolean custom;

        SplitResult(String[] tokens, boolean custom) {
            this.tokens = tokens;
            this.custom = custom;
        }
    }
}