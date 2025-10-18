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
        if(input.startsWith(CUSTOM_HEADER_PREFIX)){
            int startIndex = input.indexOf(CUSTOM_HEADER_PREFIX) + 2;
            int endIndex = input.indexOf(LITERAL_NEWLINE, startIndex);
            delimiterPattern.append("|");
            delimiterPattern.append(input,startIndex,endIndex);

            input=input.substring(endIndex+2);
        }

        return input.split(delimiterPattern.toString());
    }
}
