package calculator.controller;

import calculator.view.InputView;

public class Controller {
    private static InputView inputView = new InputView();

    public void run(){
        String expression = inputView.inputExpression();
    }
}
