package calculator.parser.util;

import calculator.exception.ExceptionUtils;
import calculator.exception.IllegalArgumentExceptionEnum;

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
        if (expression == null || expression.isEmpty()) return expression;

        String s = expression.replace("\r\n", "\n");
        int cursor = 0;
        while (cursor <= s.length() - delimiterPrefix.length()
                && s.startsWith(delimiterPrefix, cursor)) {
            int start = s.indexOf(delimiterPrefix);
            if (start == -1) break;

            int lfEnd  = s.indexOf("\n",  start + delimiterPrefix.length());
            int litEnd = s.indexOf("\\n", start + delimiterPrefix.length());

            int end, addLen;
            if (lfEnd != -1 && (litEnd == -1 || lfEnd < litEnd)) {
                end = lfEnd;  addLen = 1;
            } else if (litEnd != -1) {
                end = litEnd; addLen = 2;
            } else {
                break;
            }

            s = s.substring(0, start) + s.substring(end + addLen);
        }
        return s;
    }

    public List<String> tokenize(String expression, List<Character> customDelimiters) {
        if (expression == null || expression.isEmpty()) return new ArrayList<>();

        String body = removeCustomDelimiterInfo(expression);
        if(body.contains(delimiterPrefix)) {
            ExceptionUtils.throwIllegalArgumentException(IllegalArgumentExceptionEnum.INVALID_CHARACTER);
        }

        List<String> parts = new ArrayList<>();

        if (defaultDelimiter != null && !defaultDelimiter.isEmpty()) {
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