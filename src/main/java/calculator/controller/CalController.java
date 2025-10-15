package calculator.controller;

import calculator.service.CalService;
import calculator.view.InputView;

import java.util.List;

public class CalController {
    CalService service = new CalService();
    public void run(){
        InputView inputView = new InputView();
        String value = inputView.inputValue();
    }
}
