package calculator.cli;

import calculator.application.AddRequest;
import calculator.application.AddResult;
import calculator.application.AddUseCase;

public class ConsoleCalculator {

    private final AddUseCase useCase;
    private final InputView inputView;
    private final OutputView outputView;

    public ConsoleCalculator(AddUseCase useCase, InputView inputView, OutputView outputView) {
        this.useCase = useCase;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        outputView.showExpressionRequest();
        AddRequest request = inputView.readRequest();

        CalculationResponse response = calculate(request);
        if (response instanceof CalculationResponse.Success(int result)) {
            outputView.showResult(result);
            return;
        }
        CalculationResponse.Failure failure = (CalculationResponse.Failure) response;
        outputView.showError(failure.message());
    }

    private CalculationResponse calculate(AddRequest request) {
        try {
            AddResult result = useCase.execute(request);
            return new CalculationResponse.Success(result.value());
        } catch (IllegalArgumentException e) {
            return new CalculationResponse.Failure(e.getMessage());
        }
    }
}
