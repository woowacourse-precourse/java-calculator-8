package calculator.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Delimiters {
    private static final List<String> DEFAULT_DELIMITERS = Arrays.asList(",", ":");
    private final List<String> customDelimiters;

    public Delimiters() {
        this.customDelimiters = new ArrayList<>();
    }

    public Delimiters(String customDelimiter) {
        this.customDelimiters = new ArrayList<>();
        this.customDelimiters.add(customDelimiter);
    }

    public List<String> getAllDelimiters() {
        List<String> allDelimiters = new ArrayList<>(DEFAULT_DELIMITERS);
        allDelimiters.addAll(customDelimiters);
        return allDelimiters;
    }
}
