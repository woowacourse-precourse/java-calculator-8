package calculator.controller;

import calculator.domain.Calculator;
import calculator.view.IOHandler;

/**
 * 계산기 애플리케이션의 전체적인 흐름을 제어하는 컨트롤러.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.16
 */
public class CalculatorController {
    private final IOHandler ioHandler;
    private final Calculator calculator;

    /**
     * 컨트롤러 생성자.
     *
     * @param ioHandler  입출력을 담당할 핸들러
     * @param calculator 계산을 담당할 계산기
     */
    public CalculatorController(IOHandler ioHandler, Calculator calculator) {
        this.ioHandler = ioHandler;
        this.calculator = calculator;
    }

    /**
     * 계산기 애플리케이션의 메인 로직을 실행한다.
     */
    public void run() {
        String input = ioHandler.readInput();
        int result = calculator.calculate(input);
        ioHandler.printResult(result);
    }
}
