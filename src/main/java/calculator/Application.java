package calculator;

import calculator.application.Calculator;
import calculator.view.Input;
import calculator.view.Output;

public class Application {
    public static void main(String[] args) {
        Output.init();
        int ret = Calculator.sum(Input.readLine());
        Output.printResult(ret);
    }
}
