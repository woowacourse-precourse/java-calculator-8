package calculator;

public class ParsedInputValidator {

    public void validateOnlyDigit(String[] splitInput) {

        for (String s : splitInput) {
            for (char c : s.toCharArray()) {

                if (c < '0' || c > '9') {
                    throw new IllegalArgumentException();
                }
            }
        }
    }

    public void validateDelimiterCount(String rawInput, int splitLength, Delimiters delimiters) {

        int delimiterCount = 0;
        for (int i = 0; i < rawInput.length(); i++) {

            Character c = rawInput.charAt(i);
            if (delimiters.contains(c)) {
                delimiterCount++;
            }
        }

        if (splitLength != delimiterCount + 1) {
            throw new IllegalArgumentException();
        }
    }
}
