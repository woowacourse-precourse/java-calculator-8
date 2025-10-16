package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class UserInputNumbersParser {
    public List<Integer> parse(String userInput) {
        List<Integer> integers = new ArrayList<>();

        String customSeparator = "";

        if (userInput.contains("//")) {
            customSeparator = String.valueOf(userInput.toCharArray()[2]);
            userInput = userInput.substring(5);
        }

        String[] candidates = customSeparator.isEmpty()
                ? userInput.split("[,:]")
                : userInput.split("[,:]|" + Pattern.quote(customSeparator));

        for (String candidate : candidates) {
            if (!Character.isDigit(candidate.charAt(0))) {
                throw new IllegalArgumentException();
            }
            integers.add(Integer.parseInt(candidate));
        }

        return integers;
    }
}
