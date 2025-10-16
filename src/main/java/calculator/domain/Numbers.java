package calculator.domain;

import java.util.Arrays;

public class Numbers {

    private final int[] values;

    private Numbers(int[] values) {
        this.values = values;
        validate();
    }

    public static Numbers from(String[] numberStrings) throws IllegalArgumentException {
        int[] values = new int[numberStrings.length];
        for (int i = 0; i < numberStrings.length; i++) {
            int num = Integer.parseInt(numberStrings[i]);
            if (num < 0) {
                throw new IllegalArgumentException();
            }
            values[i] = num;
        }
        return new Numbers(values);
    }

    private void validate() {
        for (int value : values) {
            if (value < 0) {
                throw new IllegalArgumentException();
            }
        }
    }

    public int sum() {
        return Arrays.stream(values).sum();
    }

}
