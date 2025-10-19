package calculator;

public class StringCalculator {

    public static int calculate(String input) {
        if (input.isEmpty()) {
            return 0;
        }
        String[] numbers;
        numbers = parse(input);

        return sum(numbers);
    }

    private static int sum(String[] numbers) {
        int sum = 0;
        for (String numberString : numbers) {
            sum += validate(numberString);
        }
        return sum;
    }

    private static String[] parse(String input) {
        if (input.startsWith("//")) {
            return parseCustom(input);
        } else {
            return input.split(",|:");
        }
    }

    private static String[] parseCustom(String input) {

        int delimiterEndIndex = input.indexOf("\\n");
        if (delimiterEndIndex == -1 || delimiterEndIndex <= 2) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }

        String delimiter = input.substring(2, delimiterEndIndex);
        String newInput = input.substring(delimiterEndIndex + 2);
        if (newInput.isEmpty()) {
            throw new IllegalArgumentException("숫자가 입력되지 않았습니다.");
        }

        return newInput.split(delimiter);
    }

    private static int validate(String numberString) {
        try {
            int num = Integer.parseInt(numberString);
            if (num < 0) {
                throw new IllegalArgumentException("음수 계산은 불가합니다.");
            }
            return num;
        }catch (NumberFormatException e) {
            throw new IllegalArgumentException("문자 계산은 불가합니다.");
        }
    }
}

