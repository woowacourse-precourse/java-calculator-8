package calculator.parser;

import java.util.regex.Pattern;

public class NumberFormatParser {

    // 딜리미터와 숫자로 이루어진 부분 가져오기 //!@#\n1,2,3  -> (1,2,3) 부분 가져오기
    public static String getNumberFormat(String data) {
        if (!data.startsWith("//")) {
            return data;
        }
        String[] split = data.split(Pattern.quote("\\n"));

        if (split.length == 1) {
            return "";
        }

        return data.substring(data.indexOf("\\n") + 2);
    }
}
