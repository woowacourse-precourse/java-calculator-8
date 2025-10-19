package calculator;

import calculator.service.StringCalculatorService;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        StringCalculatorService service = new StringCalculatorService();

        String input = InputView.readExpression();
        int result = service.calculate(input);
        OutputView.printResult(result);
    }
}
