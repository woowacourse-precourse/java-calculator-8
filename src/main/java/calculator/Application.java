package calculator;

import calculator.controller.StringCalculatorController;
import calculator.service.StringCalculatorService;
import calculator.view.CalculatorView;

public class Application {

    /**
     * 문자열 계산기를 실행해 사용자 입력을 계산한다.
     *
     * @param args 실행 인자 (사용하지 않음)
     */
    public static void main(String[] args) {
        StringCalculatorController controller = new StringCalculatorController(new StringCalculatorService());

        String input = CalculatorView.readInput();
        Double result = controller.calculate(input);
        CalculatorView.displayResult(result);
    }
}
