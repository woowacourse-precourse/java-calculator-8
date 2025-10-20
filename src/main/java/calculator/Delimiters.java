package calculator;

import java.util.HashSet;
import java.util.Set;

public class Delimiters {

    private static final Set<Character> DEFAULT_DELIMITER_SET = Set.of(',', ':');

    private final Set<Character> values;

    public Delimiters() {
        this.values = new HashSet<>(DEFAULT_DELIMITER_SET);
    }

    public void add(Character delimiter) {
        values.add(delimiter);
    }

    public boolean contains(Character delimiter) {
        return values.contains(delimiter);
    }

    public Set<Character> getValues() {
        return values;
    }
}
