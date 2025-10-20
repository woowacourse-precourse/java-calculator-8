package calculator.model;

import java.util.regex.Pattern;

public class Validator {

    // 기본 유효성 체크(Basic)
    public void validate(String input) {
        validateIsContainSpace(input);
    }

    // 구분자 유효성 체크(Delimiter)
    public String[] validateDelimiter(String input) {
        checkCustomDelimiterPosition(input);
        String customDelimiter = extractCustomDelimiter(input);

        if (customDelimiter != null) {
            // 커스텀 구분자가 사용되었을 경우
            validateMixedDelimiters(input, customDelimiter);
        }

        // 커스텀 구분자, 기본 구분자, 숫자 외 문자가 섞여있는지 검사 후, 숫자만 추출
        return validateInvalidCharacters(input, customDelimiter);
    }

    // 숫자 유효성 체크(Number)
    public void validateNumbers(String[] numbers) {
        validateNonPositiveNumbers(numbers);
    }

    // Basic(1) : 문자열 공백 포함 여부 검사
    private void validateIsContainSpace(String input) {
        if (input.contains(" ")) {
            throw new IllegalArgumentException("입력값에 공백은 포함될 수 없습니다.");
        }
    }

    // Delimiter(1) : 커스텀 구분자 선언부 위치 검사
    private void checkCustomDelimiterPosition(String input) {
        if (input.contains("//") && !input.startsWith("//")) {
            throw new IllegalArgumentException("커스텀 구분자는 문자열의 가장 앞에 선언되어야 합니다.");
        }
    }

    // Delimiter(2) : 커스텀 구분자 추출
    private String extractCustomDelimiter(String input) {
        if (input.startsWith("//")) {
            int delimiterEndIndex = input.indexOf("\\n");
            if (delimiterEndIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 선언부가 올바르지 않습니다.");
            }

            String delimiter = input.substring(2, delimiterEndIndex);
            if (delimiter.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
            }

            return delimiter;
        }

        return null;
    }

    // Delimiter(3) : 커스텀 구분자 외 기본 구분자가 포함되어 있는지 검사
    private void validateMixedDelimiters(String input, String customDelimiter) {
        String notCustomDelimiterSection = input.substring(input.indexOf("\\n") + 2); // 커스텀 구분자 선언부를 제외한 나머지 부분

        // 커스텀 구분자 전부 제거
        String[] cleaned = notCustomDelimiterSection.split(Pattern.quote(customDelimiter));

        for (String part : cleaned) {
            if (part.contains(",") || part.contains(":")) {
                throw new IllegalArgumentException("커스텀 구분자 외 다른 구분자가 포함되어 있습니다.");
            }
        }
    }

    // Delimiter(4) : 커스텀 구분자, 기본 구분자, 숫자 외 문자가 섞여있는지 검사
    private String[] validateInvalidCharacters(String input, String customDelimiter) {
        String copiedInput = input;
        String splitPattern = ",|:"; // 기본 구분자(콤마, 콜론)

        if (customDelimiter != null) {
            copiedInput = copiedInput.substring(copiedInput.indexOf("\\n") + 2); // 커스텀 구분자 선언부를 제외한 나머지 부분
            splitPattern = Pattern.quote(customDelimiter) + "|" + splitPattern; // 커스텀 구분자 추가
        }

        String[] cleaned = copiedInput.split(splitPattern);

        if (cleaned.length == 1 && cleaned[0].isEmpty()) {
            return new String[0];
        }
        for (String part : cleaned) {
            if (!part.matches("\\d+")) { // 숫자가 아닌 경우
                throw new IllegalArgumentException("커스텀 구분자, 기본 구분자, 숫자 외 문자가 포함되어 있습니다.");
            }
        }

        return cleaned;
    }

    // Number(1) : 양수가 아닌 숫자가 포함되어 있는지 검사
    private void validateNonPositiveNumbers(String[] numbers) {
        for (String number : numbers) {
            if (Integer.parseInt(number) <= 0) {
                throw new IllegalArgumentException("양수가 아닌 숫자가 포함되어 있습니다.");
            }
        }
    }
}
