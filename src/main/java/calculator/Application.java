package calculator;

import calculator.controller.CalculatorController;
import calculator.service.StringCalculatorService;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView in = new InputView();
        OutputView out = new OutputView();
        StringCalculatorService svc = new StringCalculatorService();
        CalculatorController controller = new CalculatorController(in, out, svc);

        controller.run();
    }
}
