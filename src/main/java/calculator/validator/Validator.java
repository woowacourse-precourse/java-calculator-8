package calculator.validator;

import calculator.config.CalculatorConfig;
import calculator.separator.SeparatorExtractor;

/**
 * 사용자로부터 입력 받은 문자열의 유효성을 검증한다.
 * 2. validate() 메소드 구현
 */
public class Validator {

    private final SeparatorExtractor separatorExtractor;

    public Validator() {
        this.separatorExtractor = new SeparatorExtractor();
    }

    /**
     * 사용자가 입력한 문자열을 매개변수로 받아 검증한다.
     */
    public void validate(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력값이 null일 수 없습니다.");
        }

        // 커스텀 구분자 형식 검증
        validateCustomSeparatorFormat(input);
        
        // 뒷부분에 숫자와 구분자만 있는지 검증
        validateContent(input);
    }

    /**
     * 커스텀 구분자 형식이 올바른지 검증한다.
     */
    private void validateCustomSeparatorFormat(String input) {
        // 1. 문자열 앞 부분에 "//"가 존재하는지 체크
        if (input.contains(CalculatorConfig.CUSTOM_DELIMITER_PREFIX) && 
            !input.startsWith(CalculatorConfig.CUSTOM_DELIMITER_PREFIX)) {
            throw new IllegalArgumentException(
                "커스텀 구분자는 문자열의 맨 앞에만 선언할 수 있습니다."
            );
        }

        // 2. "\n"이 없거나 "//"와 "\n" 사이에 구분자가 있는지 확인 (빈 구분자 방지)
        if (input.startsWith(CalculatorConfig.CUSTOM_DELIMITER_PREFIX)) {

            int separatorStartIndex = CalculatorConfig.CUSTOM_DELIMITER_PREFIX.length();
            int separatorEndIndex = input.indexOf(CalculatorConfig.CUSTOM_DELIMITER_SUFFIX);
            
            if (separatorStartIndex >= separatorEndIndex) {
                throw new IllegalArgumentException(
                    "'//'와 '\\n' 사이에 구분자를 지정해야 합니다."
                );
            }
        }
    }

    /**
     * 처리할 부분에 숫자와 구분자만 있는지 검증한다.
     */
    public void validateContent(String input) {

        if (input == null || input.isEmpty()) {
            return;  // null이나 빈 문자열은 허용
        }

        // SeparatorExtractor를 사용하여 처리할 부분과 구분자를 추출
        String content = separatorExtractor.extractContent(input);
        String[] allowedSeparators = separatorExtractor.getAllowedSeparators(input);

        // 빈 내용은 허용
        if (content.isEmpty()) {
            return;
        }

        // 처리할 내용이 유효한 구분자로만 분리되는지 검증
        validateContentWithSeparators(content, allowedSeparators);
    }

    /**
     * 처리할 부분이 허용된 구분자로만 분리되는지 검증한다.
     */
    private void validateContentWithSeparators(String content, String[] allowedSeparators) {
        // SeparatorExtractor를 사용하여 구분자를 공백으로 대체한 후 숫자만 남는지 검증
        String numbers = separatorExtractor.extractNumbersOnly(content, allowedSeparators);
        
        // 전체 문자열이 숫자와 공백으로만 구성되어 있는지 검증
        if (!isNumericWithSpaces(numbers)) {
            throw new IllegalArgumentException(
                "입력 문자열에 숫자와 구분자가 아닌 문자가 포함되어 있습니다."
            );
        }
    }

    /**
     * 문자열이 숫자로만 구성되어 있는지 검증한다.
     */
    private boolean isNumericWithSpaces(String str) {
        if (str == null || str.isEmpty()) {
            return true;  // 빈 문자열은 허용
        }
        
        // ASCII 코드로 숫자(0~9: 48~57)와 공백(32) 검증
        for (char c : str.toCharArray()) {
            // 숫자를 쪼갤 때 공백으로 쪼개기 때문에 공백까지는 인정
            if (c != ' ' && (c < '0' || c > '9')) {
                return false;
            }
        }
        return true;
    }

}

