package calculator.domain;

public class StringUtils {
    private StringUtils() {}

    public static String escapeRegex(String delimiter) {
        String[] specialChars = {"\\", ".", "^", "$", "|", "?", "*", "+", "(", ")", "[", "]", "{", "}"};
        String escaped = delimiter;
        for (String ch : specialChars) {
            escaped = escaped.replace(ch, "\\" + ch);
        }
        return escaped;
    }
}