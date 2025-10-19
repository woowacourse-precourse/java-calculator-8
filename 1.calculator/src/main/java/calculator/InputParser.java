package calculator;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

    public static List<Integer> parseNumbers(String input) {
        input = input.replace("\\n", "\n");

        String delimiter = "[,:]";

        if (input.startsWith("//")) {
            int delimiterIndex = input.indexOf("\n");

            if (delimiterIndex == -1) {
                throw new IllegalArgumentException("입력 형식이 잘못되었습니다. 예: //;\\n1;2;3");
            }

            String customDelimiter = input.substring(2, delimiterIndex);

            delimiter = "[,:|" + customDelimiter + "]";

            input = input.substring(delimiterIndex + 1);
        }

        String[] tokens = input.split(delimiter);
        List<Integer> numbers = new ArrayList<>();

        for (String token : tokens) {
            token = token.trim();
            if (!token.isEmpty()) {
                numbers.add(Integer.parseInt(token));
            }
        }

        return numbers;
    }
}
