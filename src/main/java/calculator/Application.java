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

        // 사용자가 입력한 "\\n" 글자를 실제 줄바꿈 문자로 치환
        String processedInput = input.replace("\\n", "\n");

        String[] numbers;
        if (processedInput.startsWith("//") && processedInput.contains("\n")) {
            int newlineIndex = processedInput.indexOf("\n");
            String delimiter = processedInput.substring(2, newlineIndex);
            String textToSplit = processedInput.substring(newlineIndex + 1);
            numbers = textToSplit.split(Pattern.quote(delimiter));
        } else {
            numbers = processedInput.split("[,:]");
        }

        return sumAndValidate(numbers);
    }

    private static int sumAndValidate(String[] numbers) {
        int sum = 0;
        for (String numberStr : numbers) {
            String trimmed = numberStr.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            int number;
            try {
                number = Integer.parseInt(trimmed);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("입력값에 숫자가 아닌 문자가 포함되어 있습니다.");
            }

            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }

            sum += number;
        }
        return sum;
    }
}