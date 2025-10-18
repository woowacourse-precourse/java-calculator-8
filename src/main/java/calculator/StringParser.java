package calculator;

import java.util.regex.Pattern;

public class StringParser {
    public static String[] parse(String text) {

        String delimiter = "[,:]";
        String numberText = text;

        if (text.startsWith("//")) {
            int newLineIndex = text.indexOf("\n");
            String customDelimiter = text.substring(2, newLineIndex);
            numberText = text.substring(newLineIndex + 1);

            delimiter += "|" + Pattern.quote(customDelimiter);
        }

        return numberText.split(delimiter);
    }
}
