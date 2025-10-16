package calculator;

import java.util.ArrayList;
import java.util.List;

public class UserInputNumbersParser {
    public List<Integer> parseIntList(String userInput) {
        char customSeparator = ',';

        List<Integer> integers = new ArrayList<>();

        if (userInput.contains("//")) {
            char[] userInputChars = userInput.toCharArray();
            customSeparator = userInputChars[2];

            String substring = userInput.substring(5);
            userInput = substring;
        }

        for (char candidate : userInput.toCharArray()) {
            if (Character.isDigit(candidate)) {
                int digitCandidate = candidate - '0';

                if (digitCandidate < 0) {
                    throw new IllegalArgumentException();
                }
                integers.add(digitCandidate);
                continue;
            }
            if (candidate == ',') {
                continue;
            }
            if (candidate == ':') {
                continue;
            }
            if (candidate == customSeparator) {
                continue;
            }
            if (!Character.isDigit(candidate)) {
                throw new IllegalArgumentException();
            }
        }
        return integers;
    }
}
