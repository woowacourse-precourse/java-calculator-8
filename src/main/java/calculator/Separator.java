package calculator;

public class Separator {

    public String getCustomDelimiter(String input) {
        if (input.startsWith("//")) {
            int endIdx = input.indexOf("\\n");
            return input.substring(2, endIdx);
        }
        return null;
    }
}
