package calculator;

import java.util.regex.Pattern;

public class StringCalculator {

    public int calculate(String input) {
        if (input == null || input.isEmpty())
            return 0;

        String[] numbers = splitNumbers(input);

        return sum(numbers);
    }

    private String[] splitNumbers(String input) {
        String delimiter = "[,:]";
        String numbers = input;

        if (input.startsWith("//")) {
            int delimiterEndIndex = -1;
            int skipLength = 0;

            if (input.contains("\n")) {
                delimiterEndIndex = input.indexOf("\n");
                skipLength = 1;
            } else if (input.contains("\\n")) {
                delimiterEndIndex = input.indexOf("\\n");
                skipLength = 2;
            }

            if (delimiterEndIndex == -1)
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");

            String customDelimiter = input.substring(2, delimiterEndIndex);

            validateCustomDelimiter(customDelimiter);

            numbers = input.substring(delimiterEndIndex + skipLength);
            delimiter = Pattern.quote(customDelimiter);
        }

        return numbers.split(delimiter, -1);
    }

    private void validateCustomDelimiter(String delimiter) {
        if (delimiter.isEmpty())
            throw new IllegalArgumentException("구분자가 비어있습니다.");

        if (delimiter.trim().isEmpty())
            throw new IllegalArgumentException("구분자는 공백만으로 구성될 수 없습니다.");

        if (delimiter.matches(".*\\d.*"))
            throw new IllegalArgumentException("구분자에 숫자를 사용할 수 없습니다.");
    }

    private int sum(String[] numbers) {
        int total = 0;
        validate(numbers);
        for (String number : numbers)
            total += Integer.parseInt(number.trim());
        return total;
    }

    private void validate(String[] numbers) {
        for (String number : numbers) {
            String trimmed = number.trim();

            if (trimmed.isEmpty())
                throw new IllegalArgumentException("빈 값이 포함되어 있습니다.");

            try {
                int value = Integer.parseInt(trimmed);

                if (value < 0)
                    throw new IllegalArgumentException("음수는 입력할 수 없습니다.");

            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
            }
        }
    }
}
