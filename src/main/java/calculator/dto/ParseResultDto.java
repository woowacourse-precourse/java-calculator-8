package calculator.dto;

import calculator.common.Body;
import java.util.Set;

public class ParseResultDto {
    private final Body body;
    private final Set<String> delimiters;
    private final String splitRegex;

    public ParseResultDto(Body body, Set<String> delimiters, String splitRegex) {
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
