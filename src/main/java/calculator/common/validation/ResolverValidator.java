package calculator.common.validation;

public final class ResolverValidator {

    private ResolverValidator() {}

    public static void requireHasNewline(int sep) {
        if (sep < 0) {
            throw new IllegalArgumentException("잘못된 구분자 형식입니다.");
        }
    }

    public static void requireSingleCharDelimiter(String custom) {
        if (custom == null || custom.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
        }
        if (custom.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 1글자여야 합니다.");
        }
    }

    public static void requireNumbersNotBlank(String numbers) {
        if (numbers == null || numbers.isBlank()) {
            throw new IllegalArgumentException("숫자 본문이 비어 있습니다.");
        }
    }
}