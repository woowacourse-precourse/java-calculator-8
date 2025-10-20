package calculator.service;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SeparatingServices {
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.*?)\\\\n(.*)");

    public List<String> separateNumbers(String input) {
        String delimiterRegex = ",|:";

        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            input = matcher.group(2);

            delimiterRegex += "|" + Pattern.quote(customDelimiter);
        }

        String[] tokens = input.split(delimiterRegex);

        return Arrays.stream(tokens)
                .filter(h -> !h.isEmpty())
                .toList();
    }
}
