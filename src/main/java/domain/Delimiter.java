package domain;

import java.util.Arrays;
import java.util.regex.Pattern;

public class Delimiter {

    private String value;

    public Delimiter(String value) {
        this.value = value;
    }

    public void updateValue(String value) {
        this.value = value;
    }

    public int[] splitToInts(String numberPart) {
        return Arrays.stream(numberPart.split(Pattern.quote(value)))
                .mapToInt(i -> Integer.parseInt(i))
                .toArray();
    }

    public String extractNumbers(String input) {

        if (input.startsWith("//")) {
            return input.substring(5);
        }
        return input;
    }
}
