package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Parser {

    private static final List<String> DEFAULT_DELIMITERS = List.of(",", ":");

    List<String> getCustomDelimiters(String input) {
        List<String> delimiters = new ArrayList<>(DEFAULT_DELIMITERS);

        int idx = 0;
        while (idx < input.length()) {
            int start = input.indexOf("//", idx);
            if (start == -1) {
                break;
            }

            int end = input.indexOf("\\n", start);
            if (end == -1) {
                throw new IllegalArgumentException("커스텀 구분자가 올바르게 마무리되지 않았습니다.");
            }

            String custom = input.substring(start + 2, end);
            delimiters.add(custom);

            idx = end + 1;
        }

        return delimiters;
    }

    String cropInput(String input) {
        StringBuilder result = new StringBuilder(input);
        int start;

        while ((start = result.indexOf("//")) != -1) {
            int end = result.indexOf("\\n", start);
            if (end == -1) {
                throw new IllegalArgumentException("커스텀 구분자가 올바르게 마무리되지 않았습니다.");
            }
            result.delete(start, end + 2);
        }

        return result.toString();
    }

    String generateRegex(List<String> delimiters) {
        return "[" + String.join("", delimiters) + "]";
    }

    List<String> splitTokens(String input) {
        if (input.isEmpty()) {
            return List.of();
        }
        List<String> delimiters = getCustomDelimiters(input);
        String croppedInput = cropInput(input);
        String regex = generateRegex(delimiters);
        List<String> tokens = Arrays.asList(croppedInput.split(regex));

        Validator validator = new Validator();
        validator.validateTokens(tokens, delimiters, croppedInput);
        return tokens;
    }

}