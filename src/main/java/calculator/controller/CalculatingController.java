package calculator.controller;

import calculator.view.InputView;

public class CalculatingController {
    private final InputView inputView;

    public CalculatingController(InputView inputView) {
        this.inputView = inputView;
    }

    public void run() {
        String input = inputView.inputValue();
        String delimiterRegex = ",|:";

        String[] tokens = input.split(delimiterRegex);
        long sum = 0L;

        for (String token : tokens) {
            sum += Long.parseLong(token);
        }
    }
}


