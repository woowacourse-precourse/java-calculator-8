package calculator.model;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

// 커스텀 구분자 추출 및 헤더 제거 클래스.
public class DelimiterExtractor {
    private static final String HEADER_PREFIX = "//";
    private static final String HEADER_SUFFIX = "\\n";
    private String customDelimiter = "";

    public boolean hasCustomDelimiter(String input){

        return input.startsWith(HEADER_PREFIX);

    }

    public String getCustomDelimiter(String input){
        String regex = "\\//(.*?)\\\\n";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        if (matcher.find()){
            customDelimiter = matcher.group(1);
        }

        if ('0' <= customDelimiter.charAt(0) && customDelimiter.charAt(0) <= '9'){
            throw new IllegalArgumentException("[Error] 구분자는 숫자가 될 수 없습니다.");
        } else if (customDelimiter.isBlank()){
            throw new IllegalArgumentException("[Error] 커스텀 구분자는 공백이 될 수 없습니다.");
        }

        return customDelimiter;
    }

    public String stripCustomDelimiterHeader(String input){
        input = input.substring(4 + customDelimiter.length());

        return input;
    }

}