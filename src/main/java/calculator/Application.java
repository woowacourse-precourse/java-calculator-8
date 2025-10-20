package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.regex.Pattern;

public class Application {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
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
<<<<<<< HEAD
=======
        
        // 4. 입력 검증
        validateInput(inputText, numbers);
        
        // 5. 계산
        int sum = calculateSum(numbers);
        
        // 6. 결과 출력
        System.out.println("결과 : " + sum);
>>>>>>> temp-recover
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
        return Pattern.quote(customDelimiter);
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
            numbers[i] = Integer.parseInt(numberStrings[i].trim());
        }
        
        return numbers;
    }
    
    // 4. 입력 검증
    private static void validateInput(String inputText, int[] numbers) {
        // 잘못된 형식 검증
        validateCustomDelimiterFormat(inputText);
        
        // 음수 입력 검증
        validateNegativeNumbers(numbers);
        
        // 숫자가 아닌 값 검증
        validateNumberFormat(inputText);
    }
    
    // 커스텀 구분자 형식 검증
    private static void validateCustomDelimiterFormat(String inputText) {
        if (hasCustomDelimiter(inputText)) {
            int delimiterEndIndex = inputText.indexOf(CUSTOM_DELIMITER_SUFFIX);
            if (delimiterEndIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }
        }
    }
    
    // 음수 검증
    private static void validateNegativeNumbers(int[] numbers) {
        Arrays.stream(numbers)
            .filter(n -> n < 0)
            .findFirst()
            .ifPresent(n -> { throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + n); });
    }
    
    // 숫자 형식 검증
    private static void validateNumberFormat(String inputText) {
        // 커스텀 구분자가 있는 경우 숫자 부분만 추출
        String numbersText = extractNumbersText(inputText);
        String delimiter = extractDelimiter(inputText);
        
        // 구분자로 분리하여 각 부분이 숫자인지 검증
        String[] numberStrings = numbersText.split(delimiter);
        Arrays.stream(numberStrings)
            .forEach(numberString -> {
                try {
                    Integer.parseInt(numberString.trim());
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + numberString);
                }
            });
    }
    
    // 5. 계산
    private static int calculateSum(int[] numbers) {
        return Arrays.stream(numbers).sum();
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
