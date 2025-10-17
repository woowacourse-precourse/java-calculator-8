package calculator.domain.entity;

import java.util.List;

public final class Tokens {
    private final List<String> values;
    private Tokens(List<String> values) { this.values = List.copyOf(values); }
    public static Tokens of(List<String> values) {
        if (values == null) {
            //TODO:예외 처리 하기
        }
        return new Tokens(values);
    }

    public List<String> values() { return values; }
}

