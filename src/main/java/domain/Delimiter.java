package domain;

import java.util.Arrays;

public class Delimiter {

    private String value;

    public Delimiter(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void updateValue(String value) {
        this.value = value;
    }

    public int[] splitToInts(String numberPart) {
        return Arrays.stream(numberPart.split(value))
                .mapToInt(i -> Integer.parseInt(i))
                .toArray();
    }
}
