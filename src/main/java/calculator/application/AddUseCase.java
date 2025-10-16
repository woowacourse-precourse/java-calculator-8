package calculator.application;

import calculator.domain.StringCalculator;

public class AddUseCase {
    private final StringCalculator calculator;

    public AddUseCase(StringCalculator calculator) {
        this.calculator = calculator;
    }

    public int execute(String input) {
        return calculator.add(input);
    }
}
