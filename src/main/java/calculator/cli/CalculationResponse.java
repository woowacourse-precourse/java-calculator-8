package calculator.cli;

public sealed interface CalculationResponse permits CalculationResponse.Success {

    void render(OutputView outputView);

    record Success(int result) implements CalculationResponse {

        @Override
        public void render(OutputView outputView) {
            outputView.showResult(result);
        }
    }
}
