package calculator.domain;

import static calculator.domain.Constants.*;

public class Parser {
    private Parser() {}

    public static String[] parse(String input) {
        if(input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            int suffixIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
            int prefixLength = CUSTOM_DELIMITER_PREFIX.length();
            int suffixLength = CUSTOM_DELIMITER_SUFFIX.length();

            String numbers = input.substring(suffixIndex + suffixLength);
            String customDelimiter = input.substring(prefixLength, suffixIndex);
            String safeDelimiter = StringUtils.escapeRegex(customDelimiter);

            return numbers.split(safeDelimiter, -1);
        }

        return input.split(DEFAULT_DELIMITER, -1);
    }
}