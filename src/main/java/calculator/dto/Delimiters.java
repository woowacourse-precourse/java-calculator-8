package calculator.dto;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public record Delimiters(Set<String> delimiters) {

    public Delimiters(Set<String> delimiters) {
        this.delimiters = delimiters;
    }

    public void addDelimiter(String rawCustomDelimiters) {
        List<String> customDelimiters = Arrays.asList(rawCustomDelimiters.split(""));
        delimiters.addAll(customDelimiters);
    }

    public String getDelimiterToRegex() {
        return "[" + String.join("", delimiters) + "]";
    }
}
