package calculator;

import java.util.List;

public class Validator {

    void validateTokens(List<String> tokens, List<String> delimiters, String input) {
        for (String delimiter : delimiters) {
            int idx = 0;

            while ((idx = input.indexOf(delimiter, idx)) != -1) {
                if (idx + delimiter.length() >= input.length()) {
                    throw new IllegalArgumentException("구분자 '" + delimiter + "' 뒤에 숫자가 없습니다.");
                }

                char nextChar = input.charAt(idx + delimiter.length());
                if (!Character.isDigit(nextChar)) {
                    throw new IllegalArgumentException(
                            "구분자 '" + delimiter + "' 뒤에는 반드시 숫자가 와야 합니다. (현재: '" + nextChar + "')");
                }
                idx += delimiter.length();
            }
        }

        for (String token : tokens) {
            if (token == null || token.trim().isEmpty()) {
                throw new IllegalArgumentException("입력이 구분자로 끝났거나 비어 있습니다.");
            }

            try {
                int value = Integer.parseInt(token);
                if (value <= 0) {
                    throw new IllegalArgumentException("0 또는 음수는 입력할 수 없습니다.");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("입력이 정수범위를 벗어났습니다.: " + token);
            }
        }
    }

}
