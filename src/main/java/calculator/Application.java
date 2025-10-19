package calculator;


import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        InputParser inputParser = new InputParser();
        Calculator calculator = new Calculator();
        OutputView outputView = new OutputView();

        // 2.1 입력 문구 출력 및 입력 받기
        String input = inputView.readInput();

        // 2.2 입력 문자열에서 숫자를 추출하기
        String[] numberStrings = inputParser.parse(input);

        int sum = calculator.calculateSum(numberStrings);

        // 2.3 결과 반환
        outputView.printResult(sum);

    }
}
