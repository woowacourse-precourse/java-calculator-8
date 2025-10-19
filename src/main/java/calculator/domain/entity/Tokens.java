package calculator.domain.entity;

import calculator.global.exception.ErrorMessages;
import calculator.global.exception.InvalidFormatException;
import java.util.List;

public final class Tokens {
    private final List<String> values;

    private Tokens(List<String> values) {
        this.values = List.copyOf(values);
    }

    public static Tokens of(List<String> values) {
        if (values == null) {
            throw new InvalidFormatException(ErrorMessages.CUSTOM_FORMAT_ERROR
            );
        }
        return new Tokens(values);
    }

    public List<String> values() {
        return values;
    }
}

