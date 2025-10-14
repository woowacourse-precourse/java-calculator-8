package calculator.Valid;

import calculator.domain.Delimiter;
import java.util.Set;
import java.util.regex.Pattern;

public class NumberFormatValid {

    public boolean noCustomDelimiterCheck(Set<Delimiter> delimiters, String checkStr){
        String result = buildDelimiterPattern(delimiters);
        if(!checkStr.matches(result)){
            throw new IllegalArgumentException();
        }
        return true;
    }

    private String buildDelimiterPattern(Set<Delimiter> delimiters){
        // Pattern.quote() 를 사용해 정규표현식에 이스케이프 문자가 들어오는걸 방지.
        StringBuilder builder = new StringBuilder("^[0-9");
        for (Delimiter delimiter : delimiters) {
            builder.append(Pattern.quote(delimiter.getDelimiter()));
        }
        builder.append(Pattern.quote("]+$"));
        return builder.toString();
    }
}
