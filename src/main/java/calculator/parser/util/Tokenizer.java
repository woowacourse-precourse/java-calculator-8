package calculator.parser.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Tokenizer {
    private final String defaultDelimiter;
    private final String delimiterPrefix;
    private final String delimiterSuffix;

    public Tokenizer(String defaultDelimiter, String delimiterPrefix, String delimiterSuffix) {
        this.defaultDelimiter = defaultDelimiter;
        this.delimiterPrefix = delimiterPrefix;
        this.delimiterSuffix = delimiterSuffix;
    }

    private String removeCustomDelimiterInfo(String expression) {
        if(expression == null || expression.isEmpty()) {
            return expression;
        }

        int startIndex = expression.indexOf(delimiterPrefix);
        int endIndex = expression.indexOf(delimiterSuffix);

        if(endIndex == -1) {
            return expression.substring(0, startIndex) + expression.substring(endIndex + delimiterSuffix.length());
        }
        return expression;
    }

    public List<String> tokenize(String expression, List<Character> customDelimiters) {
        if (expression == null || expression.isEmpty()) return new ArrayList<>();

        String body = removeCustomDelimiterInfo(expression);

        List<String> parts = new ArrayList<>();

        if (defaultDelimiter != null) {
            for (int i = 0; i < defaultDelimiter.length(); i++) {
                parts.add(Pattern.quote(String.valueOf(defaultDelimiter.charAt(i))));
            }
        }

        if (customDelimiters != null && !customDelimiters.isEmpty()) {
            for (char ch : customDelimiters) {
                parts.add(Pattern.quote(String.valueOf(ch)));
            }
        }

        String splitRegex = parts.isEmpty() ? Pattern.quote(",") : String.join("|", parts);

        String[] arr = body.split(splitRegex);
        return new ArrayList<>(Arrays.asList(arr));
    }
}
