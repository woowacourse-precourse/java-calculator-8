package calculator.Valid;

import static calculator.parser.NumberFormatParser.getNumberFormat;

import calculator.domain.Delimiter;
import calculator.extractor.DelimiterPatternBuilder;
import java.util.List;
import java.util.regex.Pattern;

public class NumberFormatValid {

    private final DelimiterPatternBuilder delimiterPatternBuilder ;
    private final Pattern ZERO_ONLY_PATTERN = Pattern.compile("^0+$");

    public NumberFormatValid() {
        this.delimiterPatternBuilder = new DelimiterPatternBuilder();
    }

    public boolean customDelimiterCheck(List<Delimiter> delimiters, String checkStr){
        String ptn = buildDelimiterAndNumberPattern(delimiters);
        String numberFormat = getNumberFormat(checkStr);

        if(numberFormat.isEmpty()){
            return true;
        }

        if(!numberFormat.matches(ptn)){
            throw new IllegalArgumentException("지정되지 않은 구분자를 사용했습니다.");
        }

        if(!checkSingleZeroNumber(delimiters,checkStr)){
            throw new IllegalArgumentException("양수만 입력 하세요.");
        }

        return true;
    }

    private String buildDelimiterAndNumberPattern(List<Delimiter> delimiters){
        StringBuilder builder = new StringBuilder("^[0-9");

        for (Delimiter delimiter : delimiters) {
            // Pattern.quote() 를 사용해 정규표현식에 이스케이프 문자가 들어오는걸 방지.
            builder.append(Pattern.quote(delimiter.getDelimiter()));
        }

        builder.append("]+$");
        return builder.toString();
    }

    private boolean checkSingleZeroNumber(List<Delimiter> delimiters, String splitData){
        String pattern = delimiterPatternBuilder.buildRegexPattern(delimiters);
        String[] split = splitData.split(pattern);
        for (int i = 0; i < split.length; i++) {
            if (ZERO_ONLY_PATTERN.matcher(split[i]).find()){
                return false;
            }
        }
        return true;
    }

}
