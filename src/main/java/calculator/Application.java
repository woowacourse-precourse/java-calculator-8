package calculator;

import camp.nextstep.edu.missionutils.Console;
import calculator.domain.StringAddCalculator;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        String first = Console.readLine();
        String input = first;

        if (first != null && first.startsWith("//")) {
            String second = Console.readLine();
            input = first + "\n" + (second == null ? "" : second);
        }

        int sum = StringAddCalculator.add(input);
        OutputView.printResult(sum);
    }
}
