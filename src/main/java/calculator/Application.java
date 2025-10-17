package calculator;

import calculator.Valid.DelimiterFormatValid;
import calculator.controller.CalculatorController;
import calculator.service.CalculatorService;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        CalculatorService calculatorService = new CalculatorService();
        CalculatorController calculatorController = new CalculatorController(calculatorService);
        calculatorController.run();
    }
}
