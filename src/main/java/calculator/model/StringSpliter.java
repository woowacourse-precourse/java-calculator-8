package calculator.model;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringSpliter {
    public List<String> split(String input, List<String> delimiters) {
        if (input == null || input.isEmpty()) {
            return Arrays.asList();
        }

        String regex = delimiters.stream()
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));

        return Arrays.asList(input.split(regex));
    }
}
