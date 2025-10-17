package calculator.extractor;

import calculator.domain.Delimiter;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class NumberExtractor {

    private final DelimiterPatternBuilder builder;

    public NumberExtractor() {
        this.builder = new DelimiterPatternBuilder();
    }

    public List<Long> parseNumber(List<Delimiter> delimiters, String data) {
        String splitData = getSplitData(data);

        String pattern = builder.buildRegexPattern(delimiters);
        String[] numbers = splitData.split(pattern);

        return Arrays.stream(numbers)
                .filter((s) -> !s.isEmpty())
                .map(Long::valueOf)
                .toList();
    }

    private String getSplitData(String data){
        String[] split = data.split(Pattern.quote("\\n"));
        if(!data.startsWith("//")){
            return split[0];
        }
        return split[1];
    }
}
