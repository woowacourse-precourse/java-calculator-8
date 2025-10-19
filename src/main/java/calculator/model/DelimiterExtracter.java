package calculator.model;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

// 커스텀 구분자 추출 및 헤더 제거 클래스.
public class DelimiterExtracter {
    private static final String HEADER_PREFIX = "//";
    private static final String HEADER_SUFFIX = "\\n";
    private String custom = "";

    public boolean hasCustomDelimiter(String input){
        return input.startsWith(HEADER_PREFIX);
    }

    public String getCustomDelimiter(String input){
        String regex = "\\//(.*?)\\\\n";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        if (matcher.find()){
            custom = matcher.group(1);
        }

        return custom;
    }

    public String stripCustomDelimiterHeader(String input){
        input = input.replace(HEADER_PREFIX, "");
        input = input.replace(HEADER_SUFFIX, "");

        return input;
    }

    public String[] splitByDelimiters(String input){
        String[] strArr;

        strArr = input.split(",|:|" + custom);

        return strArr;
    }
}