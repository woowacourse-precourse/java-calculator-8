package calculator;

import calculator.model.Parser;
import calculator.view.InputView;
import java.util.Arrays;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        Parser parser = new Parser();

        int[] res = parser.parse(inputView.readInput());
        System.out.println(Arrays.toString(res));
    }
}
