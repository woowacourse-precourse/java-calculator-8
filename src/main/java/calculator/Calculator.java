package calculator;

public class Calculator {
    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        String[] stringNumbers = InputParser.split(text);

        int sum = 0;
        for (String s : stringNumbers) {
            sum += Integer.parseInt(s);
        }
        return sum;
    }
}
