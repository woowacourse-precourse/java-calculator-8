package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    //기본 구분자
    private static final String DEFAULT_DELIMITER = "[,:]";
    // //문자\n...
    private static final Pattern CUSTOM_DELIMITER = Pattern.compile("^//(.)\\n(.*)$");

    static int splitAndSum(String input) {
        if (input == null || input.isEmpty()) {
            return 0; //F1
        }

        String[] tokens;
        Matcher matcher=CUSTOM_DELIMITER.matcher(input);
        if (matcher.matches()) { //F3
            String delimiter = Pattern.quote(matcher.group(1));
            tokens=matcher.group(2).split(delimiter);
        } else {
            tokens=input.split(DEFAULT_DELIMITER); //F2
        }

        int sum=0;
        for(String t:tokens){
            if (t.isEmpty()) {
                //추후 구현
            }
            sum+=Integer.parseInt(t);

        }
        return sum;
    }
}
