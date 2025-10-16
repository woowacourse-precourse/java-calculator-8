package calculator.validator;

import java.util.List;

public class InputValidator {

    public static void validateUserInput(String userInput, List<Character> delimiter) {
        if (userInput.length() == 0) {
            throw new IllegalArgumentException("빈 문자열은 입력값으로 허용되지 않습니다.");
        }
        if (!Character.isDigit(userInput.charAt(0)) || !Character.isDigit(userInput.charAt(userInput.length()
                - 1))) {
            throw new IllegalArgumentException("숫자 이외에 문자는 처음과 마지막에 올 수 없습니다.");
        }
        for (int i = 1; i < userInput.length() - 1; i++) {
            char ch = userInput.charAt(i);
            char prevCh = userInput.charAt(i - 1);
            char nextCh = userInput.charAt(i + 1);
            if (!Character.isDigit(ch) && !delimiter.contains(ch)) {
                throw new IllegalArgumentException("허용되지 않은 문자는 입력할 수 없습니다.");
            }
            if (ch == '-') {
                throw new IllegalArgumentException("음수는 입력값으로 허용되지 않습니다.");
            }
            if (delimiter.contains(ch) && (!Character.isDigit(prevCh) || !Character.isDigit(nextCh))) {
                throw new IllegalArgumentException("구분자 앞 뒤에는 숫자만 허용됩니다.");
            }
        }
    }
}
