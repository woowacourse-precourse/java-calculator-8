package calculator.parser.util;

import calculator.exception.ExceptionUtils;
import calculator.pattern.PatternMatcher;
import calculator.pattern.RegexPatternMatcher;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static calculator.exception.IllegalArgumentExceptionEnum.*;


public class CustomDelimiterParser {
    private final PatternMatcher matcher;

    public CustomDelimiterParser(String prefix, String suffix) {
        prefix = prefix.replace("\\", "\\\\");
        suffix = suffix.replace("\\", "\\\\");
        String regex = String.format("%s(.*?)%s", prefix, suffix);
        this.matcher = new RegexPatternMatcher(regex);
    }

    public List<Character> getDelimiters(String expression) {
        List<String> matches = matcher.getAllMatches(expression);
        if(matches == null || matches.isEmpty()) {
            return List.of();
        }

        Set<Character> result = new LinkedHashSet<>();
        for(String match : matches) {
            validateDelimiterToken(match);
            result.add(match.charAt(0));
        }
        return new ArrayList<>(result);
    }

    private static void validateDelimiterToken(String token) {
        if(token == null || token.length() != 1) {
            ExceptionUtils.throwIllegalArgumentException(INVALID_LENGTH);
        }

        char ch = token.charAt(0);

        if(!Character.isLetterOrDigit(ch)) {
            ExceptionUtils.throwIllegalArgumentException(
                    Character.isDigit(ch) ? DIGIT_NOT_ALLOWD : INVALID_CHARACTER
            );
        }

        if(Character.isWhitespace(ch)) {
            ExceptionUtils.throwIllegalArgumentException(INVALID_CHARACTER);
        }
    }
}
