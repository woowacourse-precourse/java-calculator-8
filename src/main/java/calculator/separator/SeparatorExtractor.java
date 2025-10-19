package calculator.separator;

import calculator.config.CalculatorConfig;

/**
 * 입력 문자열에서 구분자를 추출한다.
 * 3. extractSeparator() 메소드 구현
 */
public class SeparatorExtractor {

    /**
     * 입력 문자열을 매개변수로 받는다.
     * 커스텀 구분자가 선언되어 있으면(//로 시작) 추출한다.
     * 커스텀 구분자와 실제 계산할 문자열 부분을 분리한다.
     * 기본 구분자(,, :)와 커스텀 구분자를 포함한 구분자 목록을 반환한다.
     */
    public String[] extractSeparators(String input) {
        if (input.isEmpty()) {
            return CalculatorConfig.BASE_SEPARATORS;
        }

        if (hasCustomSeparator(input)) {
            return getAllowedSeparators(input);
        }

        return CalculatorConfig.BASE_SEPARATORS;
    }

    /**
     * 커스텀 구분자 이후 실제 처리할 부분을 추출한다.
     */
    public String extractContent(String input) {
        if (input.isEmpty()) {
            return input;
        }

        if (hasCustomSeparator(input)) {
            int numbersStartIndex = input.indexOf(CalculatorConfig.CUSTOM_DELIMITER_SUFFIX) + CalculatorConfig.CUSTOM_DELIMITER_SUFFIX.length();
            return input.substring(numbersStartIndex);
        }

        return input;
    }

    /**
     * 허용된 구분자 배열을 반환한다.
     * 기본 구분자는 항상 포함하고, 커스텀 구분자가 있으면 추가한다.
     */
    public String[] getAllowedSeparators(String input) {
        // \n이 없으면 기본 구분자만 사용
        if (!input.contains(CalculatorConfig.CUSTOM_DELIMITER_SUFFIX)) {
            return CalculatorConfig.BASE_SEPARATORS;
        } 
        // \n이 있으면 기본 구분자 + 커스텀 구분자 사용
        else {
            int separatorEndIndex = input.indexOf(CalculatorConfig.CUSTOM_DELIMITER_SUFFIX);
            String customSeparator = input.substring(2, separatorEndIndex);
            
            // 기본 구분자 + 커스텀 구분자 결합
            return new String[]{",", ":", customSeparator};
        }
    }


    /**
     * 데이터에서 허용된 구분자를 모두 제거하여 숫자만 남긴다.
     */
    public String extractNumbersOnly(String content, String[] allowedSeparators) {
        String result = content;
        
        // 각 구분자를 공백으로 대체
        for (String separator : allowedSeparators) {
            result = result.replace(separator, " ");
        }
        
        return result;
    }

    private boolean hasCustomSeparator(String input) {
        return input.startsWith(CalculatorConfig.CUSTOM_DELIMITER_PREFIX);
    }

}

