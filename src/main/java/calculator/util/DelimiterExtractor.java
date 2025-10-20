package calculator.util;

import calculator.model.SplitResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterExtractor {
    private static final String DEFAULT_DELIMITER = ",|:";
    // //으로 시작하고, 그 후에 커스텀 구분자가 입력된 후, \n가 입력됨. 그 후엔 나머지 문자열이 입력됨
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.*?)\n(.*)");

    public SplitResult extract(String input) {
        String normalizedInput = input.replace("\\n", "\n");
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(normalizedInput);

        if(matcher.find()) {
            // 커스텀 문자열을 사용한 경우
            // 커스텀 문자열 찾기
            String customDelimiter = Pattern.quote(matcher.group(1));
            // 덧셈할 문자열 찾기
            String numberString = matcher.group(2);
            return new SplitResult(numberString, customDelimiter);
        }
        // 커스텀 문자열을 사용하지 않는 경우
        return new SplitResult(input, DEFAULT_DELIMITER);
    }
}