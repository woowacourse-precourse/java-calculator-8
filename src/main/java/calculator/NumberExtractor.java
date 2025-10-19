package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class NumberExtractor {

    public List<Integer> extractNumbers(String numbersPart, String delimiter) {
        String regex = delimiter.equals(",|:") ? "[,:]" : Pattern.quote(delimiter);
        String[] tokens = numbersPart.split(regex);

        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            if (token.isEmpty()) {
                continue;
            }
            try {
                numbers.add(Integer.parseInt(token));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
            }
        }
        return numbers;
    }
}
