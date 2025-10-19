package calculator.cli;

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
        try {
            outputView.showExpressionRequest();
            String input = inputView.readExpression();

            int result = useCase.execute(input);

            outputView.showResult(result);
        } catch (IllegalArgumentException e) {
            outputView.showError(e.getMessage());
        }
    }
}

