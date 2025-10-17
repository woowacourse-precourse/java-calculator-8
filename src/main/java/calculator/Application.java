package calculator;

import camp.nextstep.edu.missionutils.Console;
import controller.CalculatorController;
import domain.Delimiter;
import dto.CalculatorRequest;
import service.CalculatorService;
import view.ConsoleInput;
import view.ConsoleOutput;
import view.Input;
import view.Output;

import java.util.regex.Pattern;

public class Application {


    static Input input;
    static Output output;


    public static void main(String[] args) {

        Delimiter delimiter = new Delimiter("[,:]");
        CalculatorController calculatorController = new CalculatorController(new ConsoleInput(), new ConsoleOutput(), new CalculatorService(delimiter));
        calculatorController.run();

    }
}
