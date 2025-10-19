package calculator.domain;

public class StringCalculator {

    public static int add(String txt) {
        if (txt == null || txt.isEmpty()) return 0;

        try {
            return Integer.parseInt(txt);
        } catch (NumberFormatException e) {
            // TODO IllegalArgumentException
            return 0;
        }
    }

}
