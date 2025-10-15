package calculator;

import java.util.Arrays;

public class StringCalculator {

    public static long splitAndSum(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        String[] numbers = text.split("[,:]");

        return Arrays.stream(numbers)
                .mapToInt(Integer::parseInt)
                .sum();
    }

}
