package calculator.controller;

import calculator.domain.Calculator;
import calculator.domain.Separator;
import calculator.view.InputHandler;
import calculator.view.OutputHandler;
import java.util.ArrayList;

public class CalculatorController {
    public void run() {
        String string = InputHandler.read();
        Separator separator = new Separator(string);
        separator.findCustomDelimiter();
        ArrayList<String> operands = separator.getOperands();
        Calculator calculator = new Calculator();
        int sum = calculator.sum(operands);
        OutputHandler.print(sum);
    }
}
