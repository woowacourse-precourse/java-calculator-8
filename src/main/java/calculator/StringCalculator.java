package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class StringCalculator {

    private static final boolean ZERO_ALLOWED = false;

    public int add(String input) {
        if (input == null || input.isEmpty()) return 0;
        final Parsed parsed = parseHeader(input);
        final String[] tokens = splitBody(parsed.body, parsed.delimiters);
        final List<Integer> numbers = validateAndParse(tokens);
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }

    private Parsed parseHeader(String input) {
        if (!input.startsWith("//")) return new Parsed(input, new String[]{",", ":"});
        final int realNl = input.indexOf('\n');
        final int escNl = input.indexOf("\\n");
        int end, bodyStart;
        if (realNl > 2) { end = realNl; bodyStart = realNl + 1; }
        else if (escNl > 2) { end = escNl; bodyStart = escNl + 2; }
        else throw new IllegalArgumentException("invalid custom delimiter header");
        final String delim = input.substring(2, end);
        if (delim.length() != 1) throw new IllegalArgumentException("custom delimiter must be single character");
        return new Parsed(input.substring(bodyStart), new String[]{delim, ",", ":"});
    }

    private String[] splitBody(String body, String[] delims) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < delims.length; i++) {
            if (i > 0) sb.append("|");
            sb.append(Pattern.quote(delims[i]));
        }
        final String[] parts = body.split(sb.toString(), -1);
        for (String p : parts) if (p.isEmpty()) throw new IllegalArgumentException("empty token");
        return parts;
    }

    private List<Integer> validateAndParse(String[] tokens) {
        final List<Integer> out = new ArrayList<>(tokens.length);
        for (String t : tokens) {
            if (!t.chars().allMatch(Character::isDigit)) throw new IllegalArgumentException("non-digit included");
            final int n = Integer.parseInt(t);
            if (n < 0) throw new IllegalArgumentException("negative not allowed");
            if (!ZERO_ALLOWED && n == 0) throw new IllegalArgumentException("zero not allowed");
            out.add(n);
        }
        return out;
    }

    private static final class Parsed {
        final String body;
        final String[] delimiters;
        private Parsed(String body, String[] delimiters) { this.body = body; this.delimiters = delimiters; }
    }
}
