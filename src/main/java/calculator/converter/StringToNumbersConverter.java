package calculator.converter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static calculator.global.ErrorMessage.*;

public class StringToNumbersConverter {

    public List<Long> convert(String input) {

        List<Character> delimiters = new ArrayList<>(List.of(',',':'));

        if (input.startsWith("//")) {
            int endIdx = input.indexOf("\\n");
            if (endIdx == -1) {
                throw new IllegalArgumentException(INVALID_INPUT.getMessage());
            }

            String customDelimiter = input.substring(2, endIdx);

            if (customDelimiter.length() != 1) {
                throw new IllegalArgumentException(CUSTOM_DELIMITER_ERROR.getMessage());
            }

            delimiters.add(customDelimiter.charAt(0));
            input = input.substring(endIdx + 2);
        }

        String regex = makeRegex(delimiters);

        return Arrays.stream(input.split(regex))
                .map(str -> {
                    try {
                        return Long.parseLong(str);
                    } catch (NumberFormatException ex) {
                        boolean numericLike = !str.isEmpty() && Character.isDigit(str.charAt(str.startsWith("-") ? 1 : 0));
                        if (numericLike && str.chars().allMatch(ch -> ch == '-' || Character.isDigit(ch))) {
                            throw new IllegalArgumentException(OVERR_FLOW_ERROR.getMessage());
                        } else {
                            throw new IllegalArgumentException(NOT_NUMBER_ERROR.getMessage());
                        }
                    }
                })
                .filter(num -> {
                    if (num < 0) throw new IllegalArgumentException(NEGATIVE_INPUT_ERROR.getMessage());
                    return true;
                })
                .toList();
    }

    private String makeRegex(List<Character> delimiters) {
        StringBuilder regex = new StringBuilder("[");
        for (Character d : delimiters) {
            if ("\\[]".contains(d.toString())) regex.append("\\");
            regex.append(d);
        }
        regex.append("]");
        return regex.toString();
    }

    private void IsOverflow(String input) {

    }
}

