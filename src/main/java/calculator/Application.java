package calculator;

import calculator.controller.CalculatorController;
import calculator.model.StringAddCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        CalculatorController controller = new CalculatorController(
                new InputView(),
                new OutputView()
        );
        controller.run();
    }
}
/**
 * 확실히 스프링 빈을 안 쓰니 new로 객체를 직접 생성해서 넣어줘야하는 게 낯설었다.
 *
 */
