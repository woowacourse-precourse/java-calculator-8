package calculator.domain;

import java.util.List;

public class Operator {
    private final List<String> input;

    public Operator(List<String> input) {
        this.input = input;
    }

    public int calculateSum() {
        int result = 0;

        for (int i = 0; i < input.size(); i++) {
            result += Integer.parseInt(input.get(i));
        }

        return result;
    }
}