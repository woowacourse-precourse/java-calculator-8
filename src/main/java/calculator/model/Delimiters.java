package calculator.model;

import java.util.HashSet;
import java.util.Set;

public class Delimiters {
    private final HashSet<String> delimiters;

    public Delimiters(Set<String> delimiters) {
        this.delimiters = new HashSet<>(delimiters);
    }

    public Set<String> getDelimiters() {
        return delimiters;
    }
}
