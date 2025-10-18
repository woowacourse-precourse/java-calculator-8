package calculator.domain;

import calculator.input.InputHandler;

/**
 * 계산기 클래스
 * 모든 서브 모듈을 조합하여 하나의 계산기로서 기능을 한다.
 */
public class Calculator {

    private final InputHandler inputHandler;

    public Calculator(InputHandler inputHandler) {

        this.inputHandler = inputHandler;
    }
}