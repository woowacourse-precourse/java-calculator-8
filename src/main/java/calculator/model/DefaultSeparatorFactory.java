package calculator.model;

import java.util.List;

public class DefaultSeparatorFactory implements SeparatorFactory {
    private static final Character COMMA = ',';
    private static final Character COLON = ':';
    private static final List<Character> DEFAULT_SEPARATORS = List.of(COMMA, COLON);

    @Override
    public List<Separator> create() {
        return DEFAULT_SEPARATORS.stream()
                .map(Separator::new)
                .toList();
    }
}
