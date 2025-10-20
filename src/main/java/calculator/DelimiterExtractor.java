package calculator;

import java.util.Optional;

public class DelimiterExtractor {

    private static final int CUSTOM_DELIMITER_INDEX = 2;
    private static final int CUSTOM_DELIMITER_PREFIX_LENGTH = 5;
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    public Optional<Character> extract(String rawInput) {

        if (rawInput.length() < CUSTOM_DELIMITER_PREFIX_LENGTH) {
            return Optional.empty();
        }

        String customDelimiterStr = rawInput.substring(0, CUSTOM_DELIMITER_PREFIX_LENGTH);

        if (!customDelimiterStr.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return Optional.empty();
        }

        if (!customDelimiterStr.endsWith(CUSTOM_DELIMITER_SUFFIX)) {
            return Optional.empty();
        }

        char customDelimiter = rawInput.charAt(CUSTOM_DELIMITER_INDEX);

        if (customDelimiter >= '0' && customDelimiter <= '9') {
            return Optional.empty();
        }
        
        return Optional.of(customDelimiter);
    }
}
