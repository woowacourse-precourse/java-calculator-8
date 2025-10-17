package calculator;

public class StringAddCalculator {

    private final static String DEFUALT_DELIMITERS = ",|:";

    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] tokens = split(input);
        return 0;
    }

    private static String[] split(String input) {
        return input.split(DEFUALT_DELIMITERS);
    }

}
