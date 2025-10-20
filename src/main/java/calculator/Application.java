package calculator;

import calculator.domain.Expression;
import calculator.view.InputView;
import calculator.view.OutputView;
import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        try {
            String input = InputView.prompt();
            Expression expression = Expression.parse(input);
            OutputView.printResult(expression.calculate());
        } finally {
            Console.close();
        }
    }
}
