package calculator;

import java.util.regex.Pattern;

public class StringParser {
    public StringsDTO parse(InputDTO input) {
        String delimiter = ",|:";
        StringBuilder rawString = new StringBuilder(input.getInput());

        while (containsCustomDelimiter(rawString.toString())) {
            delimiter = getCombineDelimiter(rawString, delimiter);
        }

        String finalRawString = rawString.toString();

        return new StringsDTO(finalRawString.split(delimiter));
    }

    private boolean containsCustomDelimiter(String rawString) {
        int endIndex = rawString.indexOf("\\n");

        if (rawString.startsWith("//") && (endIndex != -1)) {
            return true;
        }
        return false;
    }

    private String getCombineDelimiter(StringBuilder rawString, String delimiter) {
        int endIndex = rawString.indexOf("\\n");

        String plusDelimiter = rawString.substring(2, endIndex);
        plusDelimiter = "|" + Pattern.quote(plusDelimiter);
        delimiter = delimiter.concat(plusDelimiter);

        endIndex += 2;
        rawString.delete(0, endIndex);

        return delimiter;
    }
}
