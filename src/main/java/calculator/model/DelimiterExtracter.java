package calculator.model;

// 커스텀 구분자 추출 및 헤더 제거 클래스.
public class DelimiterExtracter {
    private static final String HEADER_PREFIX = "//";
    private static final String HEADER_SUFFIX = "\n";

    boolean hasCustomDelimiter(String input){
        return input.startsWith(HEADER_PREFIX);
    }
}