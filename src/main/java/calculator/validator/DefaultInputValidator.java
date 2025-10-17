package calculator.validator;

import java.util.regex.Pattern;

public class DefaultInputValidator implements InputValidator {

    private static final Pattern CUSTOM_HEADER = Pattern.compile("^//.+\\\\n.*$");
    private static final Pattern VALID_DEFAULT_INPUT = Pattern.compile("^[0-9,:]*$");

    @Override
    public void validate(String input) {
        if (input == null) throw new IllegalArgumentException("[ERROR] 입력이 null입니다.");
        if (input.isBlank()) return;

        if (input.startsWith("//")) {
            if (!CUSTOM_HEADER.matcher(input).matches()) {
                throw new IllegalArgumentException("[ERROR] 커스텀 구분자 형식이 잘못되었습니다.");
            }
            return;
        }

        if (!VALID_DEFAULT_INPUT.matcher(input).matches()) {
            throw new IllegalArgumentException("[ERROR] 구분자 형식이 잘못되었습니다.");
        }
    }
}