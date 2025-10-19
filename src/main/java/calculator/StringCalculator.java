package calculator;


public class StringCalculator {

    private final Parser parser = new Parser();

    public int add(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }

        String[] numberStrings = parser.parse(text);
        Numbers numbers = new Numbers(numberStrings);

        return numbers.sum();
    }
}