package calculator.controller;

import calculator.view.*;
import calculator.domain.*;

/**
 * 전체 애플리케이션의 흐름을 제어하는 클래스입니다.
 */
public class CalculatorController {

    /**
     * View와 Model 단위 클래스간 정보 교환을 진행합니다.
     * 입력, 파싱, 합 계산, 출력순으로 진행됩니다.
     *
     * @throws IllegalArgumentException 입력값의 형식 오류, 음수 등에 의해 발생할 수 있습니다.
     */
    public void run() {
        String input = InputView.readInput();
        Parsing parser = new Parsing(input);
        Numbers numbers = parser.parsingString();
        OutputView.printResult(numbers.sum());
    }
}
