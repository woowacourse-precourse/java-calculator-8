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

            int end = input.indexOf("\n", start);
            if (end == -1) {
                break;
                // 예외처리 필요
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
            int newline = result.indexOf("\n", start);
            if (newline == -1) {
                break;
            }
            result.delete(start, newline + 1);
        }

        return result.toString();
    }

    String generateRegex(List<String> delimiters) {
        return "[" + String.join("", delimiters) + "]";
    }

    List<String> splitTokens(String input) {
        List<String> delimiters = getCustomDelimiters(input);
        String croppedInput = cropInput(input);
        String regex = generateRegex(delimiters);
        return Arrays.asList(croppedInput.split(regex));
    }

}