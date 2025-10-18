package calculator;

public class Calculator {

    public int calculateSum(String[] numberStrings) {
        int sum = 0;
        for (String number : numberStrings) {
            if (isBlankOrNull(number)) {
                continue;
            }
            String trimmedNumber = number.trim();


            int value;
            try {
                value = Integer.parseInt(trimmedNumber);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: '" + trimmedNumber + "'");
            }

            if (value < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
            }

            sum += value;
        }
        return sum;
    }

    private static boolean isBlankOrNull(String s) {
        return s == null || s.trim().isEmpty();
    }
}
