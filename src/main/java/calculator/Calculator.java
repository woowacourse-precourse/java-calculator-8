package calculator;

public class Calculator {
    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        Numbers numbers = StringParser.parse(text);
        return numbers.sum();
    }
}
