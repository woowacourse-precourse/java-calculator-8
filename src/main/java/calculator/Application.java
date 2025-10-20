package calculator;

import calculator.controller.CalculatorController;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        try {
            InputView inputView = new InputView();
            OutputView outputView = new OutputView();
            CalculatorController controller = new CalculatorController(inputView, outputView);
            
            controller.run();
        } catch (IllegalArgumentException e) {
            System.err.println("오류: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("예상치 못한 오류가 발생했습니다: " + e.getMessage());
        }
    }
}
