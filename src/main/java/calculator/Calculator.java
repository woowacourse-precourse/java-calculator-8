package calculator;

public class Calculator {
    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        return sum(StringParser.parse(text));
    }

    private int sum(String[] stringNumbers) {
        int total = 0;
        for (String s : stringNumbers) {
            total += Integer.parseInt(s);
        }
        return total;
    }
}
