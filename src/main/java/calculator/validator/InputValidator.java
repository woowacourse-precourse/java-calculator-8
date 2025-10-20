package calculator.validator;

import java.util.ArrayList;
import java.util.List;

public class InputValidator {

    public static void validateUserInput(String userInput) {
        if (userInput.trim().isEmpty()) {
            return;
        }

        List<Character> delimiters = initDelimiter();

        if (userInput.contains("\\n")) {
            String[] splitUserInput = userInput.split("\\\\n");

            String customDelimiterInput = splitUserInput[0];
            String numbersInput = splitUserInput.length == 2 ? splitUserInput[1].trim() : "";

            validateCustomDelimiterPart(customDelimiterInput, delimiters);

            validateNumberPart(numbersInput, delimiters);
        } else {
            validateNumberPart(userInput, delimiters);
        }
    }

    private static void validateCustomDelimiterPart(String customDelimiterInput, List<Character> delimiter) {
        if (customDelimiterInput.length() < 2 || !customDelimiterInput.substring(0, 2).equals("//")) {
            throw new IllegalArgumentException("커스텀 구분자 등록은 //로 시작해야 합니다.");
        }

        int idx = 2;

        for (int i = idx; i < customDelimiterInput.length(); i++) {
            delimiter.add(customDelimiterInput.charAt(i));
        }
    }

    private static void validateNumberPart(String userInput, List<Character> delimiter) {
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

    private static List<Character> initDelimiter() {
        return new ArrayList<>(List.of(',', ':'));
    }
}
