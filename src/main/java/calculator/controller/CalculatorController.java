package calculator.controller;

import calculator.view.*;
import calculator.domain.*;

public class CalculatorController {
    public void run() {
            String input = InputView.readInput();
            Parsing parser = new Parsing(input);
            Numbers numbers = parser.parsingString();
            OutputView.printResult(numbers.sum());
    }
}
