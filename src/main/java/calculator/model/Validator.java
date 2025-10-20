package calculator.model;

public class Validator {

    // 기본 유효성 체크(Basic)
    public void validate(String input) {
        validateIsContainSpace(input);
    }

    // 구분자 유효성 체크(Delimiter)
    public void validateDelimiter(String input) {
        checkCustomDelimiterPosition(input);
        String customDelimiter = extractCustomDelimiter(input);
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
            int delimiterEndIndex = input.indexOf("\n");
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
}
