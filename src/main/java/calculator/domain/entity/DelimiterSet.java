package calculator.domain.entity;

import calculator.global.config.Delimiter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class DelimiterSet {
    private final String custom;

    public DelimiterSet(String custom) {
        this.custom = custom == null ? "" : custom;
    }

    public List<String> getAllDelimiters() {
        List<String> list = Arrays.stream(Delimiter.values())
                .map(Delimiter::symbol)
                .collect(Collectors.toList());
        if (!custom.isEmpty()) {
            list.add(custom);
        }
        return List.copyOf(list);
    }
}