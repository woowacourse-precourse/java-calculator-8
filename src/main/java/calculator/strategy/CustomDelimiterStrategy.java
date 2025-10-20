package calculator.strategy;

import java.util.regex.Pattern;

public class CustomDelimiterStrategy implements DelimiterStrategy {

    private static final String DELIMITER_PREFIX = "//";
    private static final String DELIMITER_SUFFIX = "\n";

    @Override
    public String[] split(String input) {
        // 리터럴 "\n"을 실제 개행문자로 변환
        String processedInput = input.replace("\\n", "\n");

        // 커스텀 구분자 추출
        int delimiterStart = DELIMITER_PREFIX.length();
        int delimiterEnd = processedInput.indexOf(DELIMITER_SUFFIX);
        String delimiter = processedInput.substring(delimiterStart, delimiterEnd);

        // 숫자 부분 추출
        String numberPart = processedInput.substring(delimiterEnd + DELIMITER_SUFFIX.length());

        // Pattern.quote() : 특수 문자를 일반 문자로 이스케이프 처리함.
        return numberPart.split(Pattern.quote(delimiter));
    }
}
