package calculator.service;

public class InputValidator {

    private static final String CUSTOM_PREFIX = "//";
    private static final String LINE_BREAK = "\n";
    private static final String DEFAULT_REGEX = "^[0-9,:]*$";

    public void validate(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력이 null입니다.");
        }

        if (input.startsWith(CUSTOM_PREFIX)) {
            boolean hasLineBreak = input.contains(LINE_BREAK) || input.contains("\\n");
            boolean endsWithLineBreak = input.endsWith(LINE_BREAK) || input.endsWith("\\n");

            if (!hasLineBreak || endsWithLineBreak) {
                throw new IllegalArgumentException("잘못된 형식의 입력입니다. (\\n 구분자 확인)");
            }
            return;
        }

        if (!input.matches(DEFAULT_REGEX)) {
            throw new IllegalArgumentException("숫자, 쉼표(,), 콜론(:)만 입력 가능합니다.");
        }
    }
}
