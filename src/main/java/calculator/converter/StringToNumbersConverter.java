package calculator.converter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static calculator.global.ErrorMessage.*;

public class StringToNumbersConverter implements CalculatorConverter {

    @Override
    public List<Number> convert(String input) {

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
                .map(this::safeParseLong)
                .filter(num -> {
                    if (num.longValue() < 0) throw new IllegalArgumentException(NEGATIVE_INPUT_ERROR.getMessage());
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


    private Number safeParseLong(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                throw new IllegalArgumentException(OVERR_FLOW_ERROR.getMessage());
            }else {
                throw new IllegalArgumentException(NOT_NUMBER_ERROR.getMessage());
            }
        }
    }
}

