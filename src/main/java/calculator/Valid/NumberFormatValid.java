package calculator.Valid;

import calculator.domain.Delimiter;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberFormatValid {

    public boolean customDelimiterCheck(List<Delimiter> delimiters, String checkStr){
        String ptn = buildDelimiterAndNumberPattern(delimiters);
        String splitData = getSplitData(checkStr);

        if(!splitData.matches(ptn)){
            throw new IllegalArgumentException("지정되지 않은 구분자를 사용했습니다.");
        }

        return true;
    }

    private String buildDelimiterAndNumberPattern(List<Delimiter> delimiters){
        StringBuilder builder = new StringBuilder("^[1-9");

        for (Delimiter delimiter : delimiters) {
            // Pattern.quote() 를 사용해 정규표현식에 이스케이프 문자가 들어오는걸 방지.
            builder.append(Pattern.quote(delimiter.getDelimiter()));
        }

        builder.append("]+$");
        return builder.toString();
    }

    private String getSplitData(String data){
        String[] split = data.split(Pattern.quote("\\n"));
        if(!data.startsWith("//")){
            return split[0];
        }
        return split[1];
    }
}
