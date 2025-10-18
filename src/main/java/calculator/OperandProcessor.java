package calculator;

import java.util.ArrayList;
import java.util.StringTokenizer;

public class OperandProcessor {

    public static final String DEFAULT_DELIMITER = ",:";
    public static final String CUSTOM_DELIMITER_PREFIX = "//";
    public static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    public ArrayList<Integer> parseOperands(String userInput) {
        ArrayList<Integer> operands = new ArrayList<>();
        // 구분자 결정
        String delimiter = parseDelimiter(userInput);

        // 숫자 분리
        StringTokenizer tokenizer = new StringTokenizer(userInput, delimiter);
        while (tokenizer.hasMoreTokens()) {
            operands.add(parseToPositiveInt(tokenizer.nextToken()));
        }

        return operands;
    }

    private String parseDelimiter(String userInput) {
        String delimiter = DEFAULT_DELIMITER;

        if (userInput.startsWith(CUSTOM_DELIMITER_PREFIX) && userInput.contains(CUSTOM_DELIMITER_SUFFIX)) {
            // TODO 커스텀 구분자 지정한 경우
        }

        return delimiter;
    }

    private int parseToPositiveInt(String token) {
        int number;
        try {
            number = Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자입니다 : " + token);
        }

        if (number < 0) {
            throw new IllegalArgumentException("음수는 허용하지 않습니다: " + number);
        }

        return number;
    }

}
