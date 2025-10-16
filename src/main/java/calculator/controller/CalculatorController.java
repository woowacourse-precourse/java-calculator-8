package calculator.controller;

import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    //view 객체 생성
    InputView inputView = new InputView();
    OutputView outputView = new OutputView();

    public void run() {
        //입력 받기
        String inputString = inputView.readLine();

        //service로 입력 값 넘겨주기

        int result = 0;
        //결과 출력
        outputView.printResult(result);
    }

}
