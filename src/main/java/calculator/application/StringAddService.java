package calculator.application;

import calculator.domain.Calculator;

public class StringAddService {

    private final Calculator calculator;

    public StringAddService(Calculator calculator) {
        this.calculator = calculator;
    }

    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(input);
    }
}
