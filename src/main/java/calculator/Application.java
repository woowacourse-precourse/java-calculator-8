package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\n";
    private static final String DEFAULT_DELIMITER = ",|:";
    
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String inputText = Console.readLine();
        
        // 2. 구분자 처리
        String delimiter = extractDelimiter(inputText);
    }
    
    // 커스텀 구분자가 있는지 확인
    private static boolean hasCustomDelimiter(String inputText) {
        return inputText.startsWith(CUSTOM_DELIMITER_PREFIX);
    }
    
    // 구분자 처리
    private static String extractDelimiter(String inputText) {
        if (!hasCustomDelimiter(inputText)) {
            return DEFAULT_DELIMITER;
        }
        
        int delimiterEndIndex = inputText.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (delimiterEndIndex == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }
        
        String customDelimiter = inputText.substring(
            CUSTOM_DELIMITER_PREFIX.length(), 
            delimiterEndIndex
        );
        
        // 정규표현식 특수문자를 이스케이프 처리
        return java.util.regex.Pattern.quote(customDelimiter);
    }
}
