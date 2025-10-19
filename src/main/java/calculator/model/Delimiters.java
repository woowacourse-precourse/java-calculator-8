package calculator.model;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Pattern;

public class Delimiters {
    private static final Set<String> DEFAULTS = Set.of(",", ":");

    private final Set<String> tokens;
    private final String splitRegex;

    private Delimiters(final Set<String> delimiters) {
        this.tokens = Set.copyOf(delimiters);
        this.splitRegex = buildRegex(this.tokens);
    }

    public Delimiters(final Set<String> tokens, final String regex) {
        this.tokens = Set.copyOf(tokens);
        this.splitRegex = regex;
    }

    public static Delimiters defaultDelimiters() {
        return new Delimiters(DEFAULTS);
    }

    public Delimiters addFromHeader(final String header) {
        if (header == null || header.isEmpty()) {
            return this;
        }

        LinkedHashSet<String> merged = new LinkedHashSet<String>(this.tokens);
        for (int i = 0; i < header.length(); i++) {
            merged.add(String.valueOf(header.charAt(i)));
        }

        if (header.contains("\\")) {
            merged.add("n");
        }

        return new Delimiters(merged);
    }

    public Set<String> getTokens() {
        return tokens;
    }

    public String getRegex() {
        return splitRegex;
    }

    private static String buildRegex(final Set<String> toks) {
        Iterator<String> it = toks.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(Pattern.quote(it.next()));
        while (it.hasNext()) {
            sb.append('|').append(Pattern.quote(it.next()));
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "Delimiters" + tokens;
    }
}
