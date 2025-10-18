package calculator;

import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

public class InputHandler {

    private static final String PREFIX = "//";
    private static final String SUFFIX = "\n";
    private static final String DEFAULT_DELIMITER = ",:";

    public List<Integer> handleInput(String input) {
        String delimiter = DEFAULT_DELIMITER;

        if(hasCustomDelimiter(input)) {
            delimiter = findCustomDelimiter(input);
            input = input.substring(input.indexOf(SUFFIX) + 1);
        }

        StringTokenizer st = new StringTokenizer(input, delimiter);

        List<Integer> numbers = new LinkedList<>();
        while(st.hasMoreTokens()) {
            try {
                String token = st.nextToken();
                int number = Integer.parseInt(token);
                numbers.add(number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException();
            }
        }
        return numbers;
    }


    private boolean hasCustomDelimiter(String input) {
        return input.startsWith(PREFIX);
    }

    private String findCustomDelimiter(String input) {
        return input.substring(PREFIX.length(), input.lastIndexOf(SUFFIX));
    }
}
