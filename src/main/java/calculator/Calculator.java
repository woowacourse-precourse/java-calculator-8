package calculator;

import java.util.ArrayList;

public class Calculator {

    private final InputProcessor inputProcessor;
    private final Operator operator;
    private final Viewer viewer;

    public Calculator() {
        this.operator = new Operator();
        this.inputProcessor = new InputProcessor();
        this.viewer = new Viewer();
    }

    public void on() {
        String userInput = viewer.getUserInput();
        ArrayList<Integer> digits = inputProcessor.extractDigits(userInput);
        int result = operator.add(digits);
        viewer.printResult(result);
    }

}
