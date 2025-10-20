package calculator.model.splitter;

import calculator.model.delimiter.DelimiterResolver;

import java.util.ArrayList;
import java.util.List;

public class StringSplitter {

    private final DelimiterResolver delimiterResolver;

    public StringSplitter(DelimiterResolver delimiterResolver) {
        this.delimiterResolver = delimiterResolver;
    }

    public List<Integer> split(String input) {
        SplitPlan plan = delimiterResolver.resolve(input);
        String[] tokens = plan.policy().split(plan.numbers());
        return toPositiveIntegers(tokens);
    }

    private List<Integer> toPositiveIntegers(String[] tokens) {
        List<Integer> out = new ArrayList<>(tokens.length);
        for (String tk : tokens) {
            String t = requireNonBlankToken(tk);
            out.add(parseStrictPositive(t));
        }
        return out;
    }

    private int parseStrictPositive(String token) {
        try {
            int v = Integer.parseInt(token);
            if (v <= 0) {
                throw new IllegalArgumentException("양수만 허용됩니다: " + v);
            }
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }
    }

    private String requireNonBlankToken(String token) {
        if (token == null) {
            throw new IllegalArgumentException("빈 토큰이 포함되어 있습니다.");
        }
        String t = token.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException("빈 토큰이 포함되어 있습니다.");
        }
        return t;
    }
}
