package calculator.pattern;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexPatternMatcher implements PatternMatcher {
    private final Pattern pattern;

    public RegexPatternMatcher(String regex) {
        this.pattern = Pattern.compile(regex);
    }


    @Override
    public int countMatches(String expression) {
        Matcher matcher = pattern.matcher(expression);

        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    @Override
    public List<String> getAllMatches(String expression) {
        Matcher matcher = pattern.matcher(expression);

        List<String> matches = new ArrayList<>();
        while (matcher.find()) {
            matches.add(matcher.group(1));
        }
        return !matches.isEmpty() ? matches : null;
    }
}
