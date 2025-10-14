package calculator;

import calculator.controller.CalculatorController;
import calculator.service.CalculatorServiceImpl;
import calculator.utils.InputValidator;
import calculator.view.OutputView;

public class AppConfig {

    public CalculatorController calculatorController(){
        return new CalculatorController(
                new CalculatorServiceImpl(new OutputView()),
                new InputValidator());
    }
}
