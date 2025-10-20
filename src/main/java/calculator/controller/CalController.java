package calculator.controller;

import calculator.service.CalService;
import calculator.view.InputView;
import calculator.view.OutputView;

import java.util.List;

public class CalController {
    //흐름을 제어하는 중간 관리자
    private CalService service;
    public CalController(){
        service = new CalService();
    }
    public void run(){
        String input = InputView.inputValue();
        int result = service.calculate(input);
        OutputView.printResult(result);
    }
}
