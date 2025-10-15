package calculator.controller;

import calculator.model.InputProcessor;
import calculator.model.NumberCalculator;
import calculator.model.NumberList;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    public void run() {
        // 입력 받기
        String inputString = InputView.inputString();

        // 입력 문자열 출력
        OutputView.printString(inputString);

        // 입력 문자열 -> 정수 리스트로 변환
        InputProcessor inputProcessor = new InputProcessor();
        NumberList parsedInput = inputProcessor.numberStringToIntegerList(inputString);

        // 정수 리스트의 합 계산
        int result = NumberCalculator.calculateResult(parsedInput);

        // 결과 출력
        OutputView.printResult(result);
    }
}
