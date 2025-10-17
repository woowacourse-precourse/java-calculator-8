package calculator.domain;

public class Operator {
    private final String[] input;

    public Operator(String[] input) {
        this.input = input;
    }

    public int calculateSum() {
        int result = 0;

        for (int i = 0; i < input.length; i++) {
            result += Integer.parseInt(input[i]);
        }

        return result;
    }
}