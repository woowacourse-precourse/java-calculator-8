package calculator.controller;

import calculator.view.IOHandler;

public class CalculatorController {
    private final IOHandler ioHandler;

    public CalculatorController(IOHandler ioHandler) {
        this.ioHandler = ioHandler;
    }

    public void run() {
        String input = ioHandler.readInput();
        // TODO: 계산 로직
        int result = 0;
        ioHandler.printResult(result);
    }
}
