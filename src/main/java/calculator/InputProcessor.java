package calculator;

import java.util.ArrayList;
import java.util.StringTokenizer;

public class InputProcessor {

    public static final String DELIMITER = ",:";
    public static final String MINUS = "-";

    public ArrayList<Integer> extractDigits(String userInput) {
        ArrayList<Integer> digits = new ArrayList<>();
        StringTokenizer tokenizer = new StringTokenizer(userInput, DELIMITER);
        while (tokenizer.hasMoreTokens()) {
            digits.add(parseToPositiveInt(tokenizer.nextToken()));
        }
        return digits;
    }

    private int parseToPositiveInt(String token) {
        if (token.startsWith(MINUS)) {
            throw new IllegalArgumentException("음수는 입력 불가능합니다 : " + token);
        }

        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자입니다 : " + token);
        }
    }
}
