package calculator;

import calculator.controller.CalculatorController;
import calculator.view.ConsoleView;

/**
 * 프로그램 진입점
 */
public class Application {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        CalculatorController controller = new CalculatorController(view);
        controller.run();  // 프로그램 실행
    }
}

