package calculator;

public class Calculator {

    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        if (text.length() == 1) {
            return Integer.parseInt(text);
        }

        return -1;
    }
}
