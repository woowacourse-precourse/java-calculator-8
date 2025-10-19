package calculator.application;

import calculator.domain.StringCalculator;

public class AddUseCase {
    private final StringCalculator calculator;

    public AddUseCase(StringCalculator calculator) {
        this.calculator = calculator;
    }

    public AddResult execute(AddRequest request) {
        int sum = calculator.add(request.expression());
        return new AddResult(sum);
    }
}
