package calculator;

public class DelimiterParser {

    public boolean hasCustomDelimiter(String input) {
        return input.startsWith("//");
    }

    public String extractCustomDelimiter(String input) {
        int delimiterEndIndex = input.indexOf("\n");
        if (delimiterEndIndex == -1) {
            delimiterEndIndex = input.indexOf("\\n");
        }

        if (delimiterEndIndex == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }

        return input.substring(2, delimiterEndIndex);
    }

    public String extractNumbers(String input) {
        int delimiterEndIndex = input.indexOf("\n");
        int skipLength = 1;

        if (delimiterEndIndex == -1) {
            delimiterEndIndex = input.indexOf("\\n");
            skipLength = 2;
        }
        if (delimiterEndIndex == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }

        return input.substring(delimiterEndIndex + skipLength);
    }

    public String[] splitByDefaultDelimiters(String input) {
        return input.split("[,:]");
    }

    public String[] splitByCustomDelimiter(String input, String delimiter) {
        return input.split(delimiter);
    }
}