package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Parser {
    private static final String DEFAULT_DELIMITERS_REGEX = ",|:";

    public List<PositiveNumber> parse(String inputString) {
        String regex = "^//(.+)\\\\n";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(inputString);

        String delimiterForSplit = DEFAULT_DELIMITERS_REGEX;
        String numbersPart = inputString;

        if (matcher.find()) {
            delimiterForSplit = matcher.group(1);   // 커스텀 구분자 추출
            numbersPart = inputString.substring(matcher.end()); // 커스텀 구분자를 제외한 문자열 부분
        }

        String[] numberStringTokens = numbersPart.split(delimiterForSplit);

        return Arrays.stream(numberStringTokens)
                .map(String::trim)
                .map(stringToken -> new PositiveNumber(stringToken))
                .collect(Collectors.toList());
    }
}