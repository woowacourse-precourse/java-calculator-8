package calculator;

public class RegexFactory {

    public static String createRegex(Delimiters delimiters) {

        StringBuilder stringBuilder = new StringBuilder("[");

        for (Character delimiter : delimiters.getValues()) {
            stringBuilder.append(delimiter);
        }
        stringBuilder.append("]");

        return stringBuilder.toString();
    }
}
