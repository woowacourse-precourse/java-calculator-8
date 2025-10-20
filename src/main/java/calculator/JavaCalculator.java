package calculator;

import java.util.regex.Pattern;

public class JavaCalculator {
    public int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }
        String[] numbers;
        String inputNumbers = input;

        if (inputNumbers.startsWith("//")) {
            int findN = inputNumbers.indexOf('\n');
            String special = inputNumbers.substring(2, findN);
            inputNumbers = inputNumbers.substring(findN + 1);
            numbers = inputNumbers.split(Pattern.quote(special));
        }
        else {
            numbers = inputNumbers.split(",|:");
        }

        int sum = 0;
        for (String numStr : numbers) {
            if (!numStr.trim().isEmpty()) {
                    sum += Integer.parseInt(numStr.trim());
            }
        }
        return sum;
    }
}
