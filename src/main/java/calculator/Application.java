package calculator;

import calculator.domain.StringAddCaculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {

    private static final String INPUT_GUIDE_MESSAGE = "덧셈할 문자열을 입력해 주세요.";

    public static void main(String[] args) {
        InputView input = new InputView();
        StringAddCaculator calculator = new StringAddCaculator();
        OutputView output = new OutputView();

        System.out.println(INPUT_GUIDE_MESSAGE);
        String inputString = input.readInput();
        int sum = calculator.addString(inputString);
        output.printResultAddition(sum);
    }
}
