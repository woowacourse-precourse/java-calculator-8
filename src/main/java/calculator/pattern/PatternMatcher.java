package calculator.pattern;

import java.util.List;

public interface PatternMatcher {
    int countMatches(String expression);
    List<String> getAllMatches(String expression);
}
