package calculator.application;

import calculator.domain.Calculator;

public class AddUseCase {
    private final Calculator calculator;

    public AddUseCase(Calculator calculator) {
        this.calculator = calculator;
    }

    public AddResult execute(AddRequest request) {
        int sum = calculator.add(request.expression());
        return new AddResult(sum);
    }
}
