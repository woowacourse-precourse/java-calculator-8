package calculator;

import camp.nextstep.edu.missionutils.Console;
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

        input = new ConsoleInput();
        input.printInput();
        CalculatorRequest calculatorRequest = new CalculatorRequest(Console.readLine());

        int sum = calculatorService.calculate(calculatorRequest);
        output = new ConsoleOutput();
        output.printOutput(sum);

    }
}
