package calculator;

public class InputParser {
    private static final String DEFAULT_DELIMITER_PATTERN = ",|:";
    private static final String CUSTOM_HEADER_PREFIX = "//";
    private static final String LITERAL_NEWLINE = "\\n";

    public String[] parse(String input) {
        if (input == null) input = "";

        // 기본 구분자
        StringBuilder delimiterPattern = new StringBuilder(DEFAULT_DELIMITER_PATTERN);

        // 커스텀 구분자 처리
        int findIndex = input.indexOf("//");
        while (findIndex >= 0) {
            int startIndex = findIndex + 2;
            int endIndex = input.indexOf("\\n", startIndex);

            delimiterPattern.append("|");
            delimiterPattern.append(input, startIndex, endIndex);

            findIndex = input.indexOf("//", endIndex + 1);
        }

        int last = input.lastIndexOf("\\n");
        String numbersPart = input;
        if(last >= 0) {
            numbersPart = input.substring(last + 2);
        }
        return numbersPart.split(delimiterPattern.toString());
    }
}
