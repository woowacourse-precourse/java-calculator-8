package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberParser {
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("^//(.)\\\\n(.*)");
    private static final String DEFAULT_DELIMITERS = ",|:";

    public String[] parseNumbers(String input) {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (matcher.matches()) {
            return customParseNumbers(matcher);
        }
        return input.split(DEFAULT_DELIMITERS, -1);
    }

    private String[] customParseNumbers(Matcher matcher) {
        String customDelimiter = Pattern.quote(matcher.group(1));
        String numbersPart = matcher.group(2);

        validateDelimiterIsNumeric(customDelimiter);

        if(numbersPart.isEmpty()){
            return new String[0];
        }
        // 커스텀 구분자와 기본 구분자를 모두 포함하도록 변경(요구사항이 애매하므로 이렇게 처리)
        String finalDelimiters = DEFAULT_DELIMITERS + "|" + customDelimiter;
        return numbersPart.split(finalDelimiters);
    }

    /**
     * 구분자가 숫자인 경우 예외를 발생시킵니다.("//1\n123"와 같은 입력 방지)
     * @param delimiter 검증할 구분자 문자열
     */
    private void validateDelimiterIsNumeric(String delimiter) {
        // 구분자가 숫자인지 확인(이미 구분자는 한글자를 보장하므로 첫번째 문자만 확인)
        if (Character.isDigit(delimiter.charAt(0))) {
            throw new IllegalArgumentException("구분자로는 숫자를 사용할 수 없습니다.");
        }
    }
}
