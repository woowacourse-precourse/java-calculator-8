package calculator;

public class Calculator {
    private static final int ZERO = 0;

    public int calculateSum(String[] numberStrings) {
        Number sum = Number.ZERO;
        for (String number : numberStrings) {
            if (isBlankOrNull(number)) {
                continue;
            }
            Number num = Number.of(number);
            sum = sum.add(num);
        }
        return sum.intValue();
    }

    private static boolean isBlankOrNull(String s) {
        return s == null || s.trim().isEmpty();
    }
}
