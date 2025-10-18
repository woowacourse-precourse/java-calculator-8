package calculator.model.parser;

import calculator.model.dto.ParsedInput;

import java.util.regex.Pattern;

import static calculator.constants.Delimiter.CUSTOM_SEPARATOR_PREFIX;
import static calculator.constants.Delimiter.CUSTOM_SEPARATOR_SUFFIX;

public class CustomDelimiterExtractor {

    private static final String INVALID_CUSTOM_DELIMITER_MESSAGE = "잘못된 커스텀 구분자 형식입니다. 입력: ";

    public static ParsedInput extract(String input) {
        String normalized = normalizeInput(input);
        ensureValidFormat(normalized);

        String delimiter = extractDelimiter(normalized);
        String numbersPart = extractNumbersPart(normalized);

        return createParsedInput(delimiter, numbersPart);
    }

    private static String normalizeInput(String input) {
        return input.replace("\\n", "\n");
    }

    private static void ensureValidFormat(String input) {
        if (!input.startsWith(CUSTOM_SEPARATOR_PREFIX) || !input.contains(CUSTOM_SEPARATOR_SUFFIX)) {
            throw new IllegalArgumentException(INVALID_CUSTOM_DELIMITER_MESSAGE + input);
        }
    }

    private static String extractDelimiter(String input) {
        int suffixIndex = input.indexOf(CUSTOM_SEPARATOR_SUFFIX);
        return input.substring(CUSTOM_SEPARATOR_PREFIX.length(), suffixIndex);
    }

    private static String extractNumbersPart(String input) {
        int suffixIndex = input.indexOf(CUSTOM_SEPARATOR_SUFFIX);
        String numbersPart = input.substring(suffixIndex + CUSTOM_SEPARATOR_SUFFIX.length());
        if (numbersPart.isEmpty() || numbersPart.contains("\n")) {
            throw new IllegalArgumentException(INVALID_CUSTOM_DELIMITER_MESSAGE + input);
        }
        return numbersPart;
    }

    private static ParsedInput createParsedInput(String delimiter, String numbersPart) {
        String delimiterRegex = Pattern.quote(delimiter);
        return new ParsedInput(numbersPart, delimiterRegex);
    }
}