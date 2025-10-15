package calculator;

/**
 * 입력 문자열에서 구분자를 추출하고 숫자 부분과 분리하는 파서
 * 
 * 기본 구분자(쉼표, 콜론)와 커스텀 구분자(//구분자\n 형식)를 처리한다.
 */
public class DelimiterParser {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    
    /**
     * 입력 문자열을 파싱하여 구분자와 숫자 부분을 분리한다.
     * 
     * @param input 파싱할 입력 문자열
     * @return 파싱 결과
     * @throws IllegalArgumentException 잘못된 커스텀 구분자 형식인 경우
     */
    public ParsedInput parse(String input) {
        if (!input.startsWith(CUSTOM_PREFIX)) {
            return new ParsedInput(DEFAULT_DELIMITER, input);
        }
        
        return parseCustomDelimiter(input);
    }
    
    private ParsedInput parseCustomDelimiter(String input) {
        int delimiterEnd = findDelimiterEnd(input);
        String customDelimiter = extractAndValidateCustomDelimiter(input, delimiterEnd);
        String delimiter = "[,:" + customDelimiter + "]";
        String numbers = extractNumbers(input, delimiterEnd);
        
        return new ParsedInput(delimiter, numbers);
    }
    
    private int findDelimiterEnd(String input) {
        int delimiterEnd = input.indexOf("\\n");
        if (delimiterEnd == -1) {
            delimiterEnd = input.indexOf("\n");
        }
        if (delimiterEnd == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다. //구분자\\n 형식으로 입력해주세요.");
        }
        return delimiterEnd;
    }
    
    private String extractAndValidateCustomDelimiter(String input, int delimiterEnd) {
        String customDelimiter = input.substring(2, delimiterEnd);
        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
        }
        if (customDelimiter.length() > 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 문자만 가능합니다: " + customDelimiter);
        }
        return customDelimiter;
    }
    
    private String extractNumbers(String input, int delimiterEnd) {
        int numbersStart = delimiterEnd + (input.charAt(delimiterEnd) == '\\' ? 2 : 1);
        return input.substring(numbersStart);
    }
}