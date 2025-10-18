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
        
        // 3. 문자열 분리 및 숫자 추출
        String numbersText = extractNumbersText(inputText);
        int[] numbers = parseNumbers(numbersText, delimiter);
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
    
    // 실제 계산할 숫자 문자열 추출
    private static String extractNumbersText(String inputText) {
        if (!hasCustomDelimiter(inputText)) {
            return inputText;
        }
        
        int delimiterEndIndex = inputText.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (delimiterEndIndex == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }
        
        return inputText.substring(delimiterEndIndex + CUSTOM_DELIMITER_SUFFIX.length());
    }
    
    // 문자열을 구분자로 분리하여 숫자 배열로 변환
    private static int[] parseNumbers(String numbersText, String delimiter) {
        // 빈 문자열 처리
        if (numbersText.isEmpty()) {
            return new int[]{0};
        }
        
        // 구분자를 기준으로 문자열 분리
        String[] numberStrings = numbersText.split(delimiter);
        
        // 분리된 문자열을 숫자로 변환
        int[] numbers = new int[numberStrings.length];
        for (int i = 0; i < numberStrings.length; i++) {
            try {
                numbers[i] = Integer.parseInt(numberStrings[i].trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + numberStrings[i]);
            }
        }
        
        return numbers;
    }
}
