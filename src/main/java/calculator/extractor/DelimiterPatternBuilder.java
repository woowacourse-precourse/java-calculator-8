package calculator.extractor;

import calculator.domain.Delimiter;

import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class DelimiterPatternBuilder {

    // 커스텀 구분자로 한번에 숫자 분할 하기 위한 동적 정규 표현식 반환
    public String buildRegexPattern(List<Delimiter> delimiters) {
        String quotedDelimiters = delimiters.stream()
                .map((n) -> Pattern.quote(n.getDelimiter()))
                .collect(Collectors.joining());
        return "[" + quotedDelimiters + "]";
    }
}

