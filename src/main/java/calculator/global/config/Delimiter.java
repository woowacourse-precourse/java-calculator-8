package calculator.global.config;

import java.util.Arrays;
import java.util.List;

public enum Delimiter {
    COMMA(","), COLON(":");

    private final String symbol;

    Delimiter(String s) {
        this.symbol = s;
    }

    public String symbol() {
        return symbol;
    }

    public static List<String> symbols() {
        return Arrays.stream(values())
                .map(Delimiter::symbol)
                .toList();
    }
}
