package adder;

import java.util.regex.Pattern;

public class Add {
    public static int add(String input, boolean isDefault) {

        int sum = 0;
        String[] numbers;

        if (isDefault) {
            numbers = input.split("[,:]");
        } else {
            char customDelimiter = input.charAt(2);
            String[] parts = input.split("\\\\n", -1);
            numbers = parts[1].split(Pattern.quote(String.valueOf(customDelimiter)));
        }

        if (numbers[0].isEmpty()) {
            return 0;
        }

        for (String number : numbers) {
            sum += Integer.parseInt(number);
        }

        return sum;
    }
}
