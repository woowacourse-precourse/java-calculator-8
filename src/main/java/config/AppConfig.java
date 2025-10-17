package config;

import controller.CalculatorController;
import domain.Delimiter;
import service.CalculatorService;
import view.ConsoleInput;
import view.ConsoleOutput;
import view.Input;
import view.Output;

// Factory 객체
public class AppConfig {


    public CalculatorController calculatorController() {
        Delimiter delimiter = new Delimiter("[,:]");
        CalculatorService service = new CalculatorService(delimiter);
        Input input = new ConsoleInput();
        Output output = new ConsoleOutput();
        return new CalculatorController(input, output, service);
    }

}
