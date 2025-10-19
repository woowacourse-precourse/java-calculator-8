package calculator;

final class CalculatorValidator {

    private CalculatorValidator() {}

    static void checkInputIsNotNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException("문자열은 반드시 입력해야합니다.");
        }
    }

    static void checkCustomDelimiterExists(int closerIdx) {
        if (closerIdx < 0) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류: 리터럴 \\n 누락");
        }
    }

    static void checkCustomDelimiterLengthIsOne(String delimiterPart) {
        if (delimiterPart == null || delimiterPart.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 반드시 1문자여야 합니다.");
        }
    }

    static void checkCustomDelimiterIsNotDigit(char delimiter) {
        if (Character.isDigit(delimiter)) {
            throw new IllegalArgumentException("숫자는 커스텀 구분자로 활용할 수 없습니다: " + delimiter);
        }
    }

    static void checkTokenNotEmpty(String token) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("잘못된 입력: 비어있는 숫자 토큰");
        }
    }

    static void checkTokenHasNoWhitespace(String token) {
        if (token.chars().anyMatch(Character::isWhitespace)) {
            throw new IllegalArgumentException("잘못된 입력: 공백 포함");
        }
    }

    static void checkTokenIsInteger(String token) {
        if (!token.matches("-?\\d+")) {
            throw new IllegalArgumentException("숫자가 아닌 값 포함: " + token);
        }
    }

    static void checkIsPositive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("양수(1 이상)만 허용: " + value);
        }
    }

}
