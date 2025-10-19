package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Calculator {

    private static final String DEFAULT_SEPARATOR = ",|:";

    public static int run (String input) {

        // 구분자와 숫자 영역 분리
        String separator = DEFAULT_SEPARATOR;
        String numberPart = input;

        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(input);
        if(matcher.find()) {
            separator += "|" + Pattern.quote(matcher.group(1));
            numberPart = matcher.group(2);
        }



    }

}
