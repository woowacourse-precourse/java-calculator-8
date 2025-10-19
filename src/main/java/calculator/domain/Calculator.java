package calculator.domain;

public class Calculator {

    public int calculate(String txt) {
        if (txt == null || txt.isEmpty()) return 0;

        StringParser parser = new StringParser(txt);
        Numbers numbers = parser.parse();

        return numbers.sum();
    }

}
