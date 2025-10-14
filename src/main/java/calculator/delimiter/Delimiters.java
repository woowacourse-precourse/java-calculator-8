package calculator.delimiter;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class Delimiters {

    private static final Set<Delimiter> DEFAULT_DELIMITERS = Set.of(
            new Delimiter(","),
            new Delimiter(":")
    );

    private final Set<Delimiter> delimiters = new HashSet<>();

    public Delimiters() {
        delimiters.addAll(DEFAULT_DELIMITERS);
    }

    public Delimiters(final Delimiter delimiter) {
        this();
        this.delimiters.add(delimiter);
    }

    public Set<Delimiter> getDelimiters() {
        return Collections.unmodifiableSet(delimiters);
    }
}
