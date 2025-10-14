package calculator;

import java.util.ArrayList;
import java.util.List;

public final class Delimiters {

    private static final List<Delimiter> DEFAULT_DELIMITERS = List.of(
            new Delimiter(","),
            new Delimiter(":")
    );

    private final List<Delimiter> delimiters = new ArrayList<>();

    public Delimiters() {
        delimiters.addAll(DEFAULT_DELIMITERS);
    }

    public void register(final Delimiter delimiter) {
        delimiters.add(delimiter);
    }

    public List<Delimiter> getDelimiters() {
        return delimiters;
    }
}
