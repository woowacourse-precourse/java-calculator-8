package calculator;

import java.util.ArrayList;
import java.util.List;

public class Separator {

    public String getCustomDelimiter(String input) {
        if (input.startsWith("//")) {
            int endIdx = input.indexOf("\\n");
            return input.substring(2, endIdx);
        }
        return null;
    }

    public List<Integer> getNumbers(String input, String delimiter) {
        String[] tokens = input.split(delimiter);

        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(Integer.parseInt(token));
        }
        return numbers;
    }
}
