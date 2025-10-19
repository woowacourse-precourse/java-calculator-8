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

        try {
            CalculationResponse response = calculate(request);
            response.render(outputView);
        } catch (IllegalArgumentException e) {
            outputView.showError(e.getMessage());
            throw e;
        }
    }

    private CalculationResponse calculate(AddRequest request) {
        AddResult result = useCase.execute(request);
        return new CalculationResponse.Success(result.value());
    }
}
