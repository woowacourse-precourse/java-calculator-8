package calculator.common;

import java.util.Set;

public class ParseResult {
    private final Body body;
    private final Set<String> delimiters;
    private final String splitRegex;

    public ParseResult(Body body, Set<String> delimiters, String splitRegex) {
        this.body = body;
        this.delimiters = delimiters;
        this.splitRegex = splitRegex;
    }

    public Body getBody() {
        return body;
    }

    public Set<String> getDelimiters() {
        return delimiters;
    }

    public String getSplitRegex() {
        return splitRegex;
    }
}
