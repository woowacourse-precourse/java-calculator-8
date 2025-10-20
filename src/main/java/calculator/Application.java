package calculator;

import calculator.controller.CalculatorController;
import calculator.domain.PlusCalculator;
import calculator.io.InputHandler;
import calculator.io.OutputHandler;
import calculator.service.CalculatorService;
import calculator.service.strategy.PlusStrategy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        Map<String, PlusStrategy> operations = new HashMap<>();
        CalculatorService calculatorService = new CalculatorService(operations);
        calculatorService.initialize();

        CalculatorController controller = new CalculatorController(calculatorService,
                new InputHandler(calculatorService),
                new OutputHandler(new InputHandler(calculatorService), calculatorService));
        controller.run();
    }
}
