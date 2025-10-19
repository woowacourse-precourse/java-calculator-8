package calculator.divider;

import calculator.domain.Delimiters;
import java.util.Arrays;
import java.util.List;

public class InputDivider {

    public static List<String> divideByParsers(Delimiters delimiters, String parsingTarget) {
        String separator = delimiters.buildSeparator();
        return Arrays.stream(parsingTarget.split(separator))
                .toList();
    }

    public static String divideByIndex(int parsingIndex, String parsingTarget) {
        return parsingTarget.substring(parsingIndex);
    }
}
