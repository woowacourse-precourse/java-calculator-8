package calculator;

public class Calculator {
    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        String[] stringNumbers = InputParser.split(text);

        Numbers numbers = new Numbers(stringNumbers);

        Number result = numbers.sum();

        return result.toInt();
    }
}
