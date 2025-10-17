package calculator;

import camp.nextstep.edu.missionutils.Console;
import controller.CalculatorController;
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
    static CalculatorService calculatorService = new CalculatorService();



    public static void main(String[] args) {

        CalculatorController calculatorController = new CalculatorController(new ConsoleInput(), new ConsoleOutput(), new CalculatorService());
        calculatorController.run();

    }
}
