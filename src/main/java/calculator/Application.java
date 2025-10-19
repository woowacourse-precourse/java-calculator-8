package calculator;

import calculator.application.AddUseCase;
import calculator.cli.ConsoleCalculator;
import calculator.cli.ConsoleInputView;
import calculator.cli.ConsoleOutputView;
import calculator.domain.StringCalculator;

public class Application {
    public static void main(String[] args) {
        AddUseCase useCase = new AddUseCase(new StringCalculator());
        ConsoleCalculator calculator = new ConsoleCalculator(
            useCase,
            new ConsoleInputView(),
            new ConsoleOutputView()
        );
        calculator.run();
    }
}
