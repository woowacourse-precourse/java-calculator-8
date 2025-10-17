package config;

import controller.CalculatorController;
import domain.Delimiter;
import service.CalculatorService;
import view.ConsoleInput;
import view.ConsoleOutput;
import view.Input;
import view.Output;

public class AppConfig {

    private final CalculatorController calculatorController;
    private final CalculatorService calculatorService;
    private final Delimiter delimiter;
    private final Input input;
    private final Output output;

    public AppConfig() {
        // 클래스 의존성 주입
        this.delimiter = new Delimiter("[,:]");
        this.calculatorService = new CalculatorService(delimiter);
        this.input = new ConsoleInput();
        this.output = new ConsoleOutput();
        this.calculatorController = new CalculatorController(input, output, calculatorService);

        // 의존성 주입 후 Controller 실행
        calculatorController.run();
    }


}
