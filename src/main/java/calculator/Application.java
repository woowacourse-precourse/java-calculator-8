package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result = calculateSum(input);

        System.out.println("결과 : " + result);
    }

    public static int calculateSum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String processedInput = input.replace("\\n", "\n");

        String textToSplit = processedInput;
        String delimiter = "[,:]";

        if (processedInput.startsWith("//") && processedInput.contains("\n")) {
            int newlineIndex = processedInput.indexOf("\n");
            delimiter = processedInput.substring(2, newlineIndex);
            textToSplit = processedInput.substring(newlineIndex + 1);
        }

        String[] numbers = textToSplit.split(Pattern.quote(delimiter));
        int sum = 0;

        for (String numberStr : numbers) {
            if (!numberStr.trim().isEmpty()) {
                sum += Integer.parseInt(numberStr.trim());
            }
        }

        return sum;
    }
}