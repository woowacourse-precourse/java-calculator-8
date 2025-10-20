package calculator;

public class StringCalculator {

    public int calculate(String input) {

        if (input == null) {
            throw new IllegalArgumentException("입력값이 null입니다.");
        }

        if (input.isEmpty()) {
            return 0;
        }

        // 기본 구분자
        if (input.contains(",") || input.contains(":")) {
            String[] numbers = input.split("[,:]");
            return sum(numbers);
        }

        // 커스텀 구분자
        if (input.startsWith("//")) {
            return calculateWithCustomDelimiter(input);
        }

        return Integer.parseInt(input);
    }

    private int sum(String[] numbers) {
        int total = 0;
        for (String number : numbers) {
            int num = Integer.parseInt(number);
            validatePositive(num);
            total += num;
        }
        return total;
    }

    private int calculateWithCustomDelimiter(String input) {
        int endIndex = input.indexOf("\n");
        String customDelimiter = input.substring(2, endIndex);
        String num = input.substring(endIndex + 1);

        String[] numbers = num.split(customDelimiter);
        return sum(numbers);
    }

    private void validatePositive(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("양수만 입력할 수 있습니다.");
        }
    }
}
