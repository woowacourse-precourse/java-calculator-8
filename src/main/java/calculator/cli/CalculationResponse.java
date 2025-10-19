package calculator.cli;

public sealed interface CalculationResponse permits CalculationResponse.Success, CalculationResponse.Failure {

    record Success(int result) implements CalculationResponse {
    }

    record Failure(String message) implements CalculationResponse {
    }
}
