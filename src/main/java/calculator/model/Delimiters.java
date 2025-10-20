package calculator.model;

import java.util.regex.Pattern;

// 구분자 정보를 관리하는 도메인 클래스
public final class Delimiters {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_SUFFIX = "\n";
    
    // 실제 사용될 구분자 정규식 패턴
    private final String regex;
    
    private Delimiters(String regex) {
        this.regex = regex;
    }
    
    // 입력 문자열로부터 구분자 정보를 추출하여 Delimiters 객체 생성
    public static Delimiters from(String input) {
        if (hasCustomDelimiter(input)) {
            validateCustomDelimiterFormat(input);
            String customDelimiter = extractCustomDelimiter(input);
            String combinedRegex = "[" + customDelimiter.replaceAll("\\[|\\]", "") + 
                    ",:]";
            return new Delimiters(combinedRegex);
        }
        return new Delimiters(DEFAULT_DELIMITER);
    }
    
    // 입력 문자열에 커스텀 구분자가 포함여부 확인
    private static boolean hasCustomDelimiter(String input) {
        return input != null && input.startsWith(CUSTOM_PREFIX) && 
                (input.contains(CUSTOM_SUFFIX) || input.contains("\r"));
    }
    
    // 커스텀 구분자 형식의 유효성을 검증 
    private static void validateCustomDelimiterFormat(String input) {
        if (!input.startsWith(CUSTOM_PREFIX)) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류");
        }
        
        if (input.contains("\r")) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류");
        }
        
        int newlineIndex = input.indexOf(CUSTOM_SUFFIX);
        if (newlineIndex == -1 || newlineIndex == CUSTOM_PREFIX.length()) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류");
        }
        
        String delimiter = input.substring(CUSTOM_PREFIX.length(), newlineIndex);
        if (delimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류");
        }
    }
    
    // 입력 문자열에서 커스텀 구분자를 추출하고 정규식 특수문자를 이스케이프 처리
    private static String extractCustomDelimiter(String input) {
        int start = CUSTOM_PREFIX.length();
        int end = input.indexOf(CUSTOM_SUFFIX);
        String delimiter = input.substring(start, end);
        return Pattern.quote(delimiter);
    }
    
    // 입력 문자열에서 커스텀 구분자 헤더 제거 
    public String stripHeader(String input) {
        if (hasCustomDelimiter(input)) {
            int headerEnd = input.indexOf(CUSTOM_SUFFIX) + CUSTOM_SUFFIX.length();
            return input.substring(headerEnd);
        }
        return input;
    }
    
    // 구분자 정규식 패턴을 반환
    public String regex() {
        return regex;
    }
}
