package calculator;

import calculator.Controller.CalculatorController;
import calculator.service.CalculateService;
import calculator.view.ExceptionView;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        ExceptionView exceptionView = new ExceptionView();

        CalculateService calculateService = new CalculateService();

        CalculatorController controller =
                new CalculatorController(inputView, outputView, calculateService);

        try {
            controller.run();
        } catch (IllegalArgumentException e) {
            exceptionView.printExceptionOutput(e.getMessage());
            throw e;
        }
    }
}
