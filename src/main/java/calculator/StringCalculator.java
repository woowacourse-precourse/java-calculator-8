package calculator;

import camp.nextstep.edu.missionutils.Console;

public class StringCalculator {

    public void run() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result = calculate(input);
        System.out.println("결과 : " + result);
    }

    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = getDelimiter(input);
        String numbersText = getNumbersText(input);
        String[] numbers = numbersText.split(delimiter);

        return sumNumbers(numbers);
    }


    private String getDelimiter(String input) {
        if (input.startsWith("//")) {
            int delimiterEndIndex = input.indexOf("\\n");
            if (delimiterEndIndex == -1) {
                delimiterEndIndex = input.indexOf('\n');
            }
            String customDelimiter = input.substring(2, delimiterEndIndex);
            return "[" + customDelimiter + ",:]";
        }
        return "[.:]";
    }

    private String getNumbersText(String input) {
        if (input.startsWith("//")) {
            int delimiterEndIndex = input.indexOf("\\n");
            if (delimiterEndIndex == -1) {
                delimiterEndIndex = input.indexOf('\n');
            }
            return input.substring(delimiterEndIndex + 2);
        }
        return input;
    }

    private int sumNumbers(String[] numbers) {
        int sum = 0;
        for (String number : numbers) {
            if (!number.isEmpty()) {
                int num = Integer.parseInt(number.trim());
                validatePositiveNumber(num);
                sum += num;
            }
        }
        return sum;
    }

    private void validatePositiveNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
    }
}
