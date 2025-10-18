package calculator.parser;

import calculator.dto.Delimiters;

import java.util.regex.Pattern;

public interface Parser {
    static final Pattern CUSTOM_DELIMITER_SPECIFIER = Pattern.compile("^//.{1}\\\\n.*");
    static final Pattern DEFAULT_DELIMITER_PATTERN = Pattern.compile("^[,:0-9].*");

    String[] parse(Delimiters delimiters, String input);

    static Parser of(String input) {
        if (CUSTOM_DELIMITER_SPECIFIER.matcher(input).matches()) {
            return new CustomParser();
        }
        if (DEFAULT_DELIMITER_PATTERN.matcher(input).matches() || input.isBlank()) {
            return new DefaultParser();
        }
        throw new IllegalArgumentException("[ERROR] 입력 형식에 맞지 않습니다.");
    }
}