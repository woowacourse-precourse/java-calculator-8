package calculator;


import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        try {
            String input = inputView.getUserInput();
            List<String> delimiter = new ArrayList<>(List.of(",", ":"));
            if (input.startsWith("//")) {
                int newlineIndex = input.indexOf("\\n");

                if (newlineIndex != -1) {
                    String delimiterStr = input.substring(2, newlineIndex);
                    delimiter.add(delimiterStr);
                    input = input.substring(newlineIndex + 2);
                }
            }

            StringBuilder regexBuilder = new StringBuilder();
            regexBuilder.append("[");
            for (String delim : delimiter) {
                regexBuilder.append(delim);
            }
            regexBuilder.append("]");

            String regex = regexBuilder.toString();
            String[] numbers = input.split(regex);

            int answer = 0;
            for (String number : numbers) {
                if (number.isEmpty()) {
                    continue;
                }
                int n = Integer.parseInt(number);
                if (n < 0) {
                    throw new IllegalArgumentException();
                }
                answer += n;
            }
            outputView.printOutput(answer);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException();
        }

    }

    private static int sumNumbers(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

}
