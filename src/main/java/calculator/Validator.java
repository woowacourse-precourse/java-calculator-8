package calculator;

public class Validator {

    private static final String ERROR_INVALID_CHARACTER = "구분자가 아닌 문자가 포함되어 있습니다.";

    public void validateTokens(String[] tokens) {
        for (String token : tokens) {
            if (!token.matches("\\d+")) {
                throw new IllegalArgumentException(ERROR_INVALID_CHARACTER);
            }
        }
    }
}
