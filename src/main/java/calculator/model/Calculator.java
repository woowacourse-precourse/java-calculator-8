package calculator.model;

public class Calculator {
    public int sum(String[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return 0;
        }

        int total = 0;
        for (String part : numbers) {
            if (part == null) {
                throw new IllegalArgumentException("배열에 null이 포함되어 있습니다.");
            }
            try {
                total += Integer.parseInt(part);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + part, e);
            }
        }

        return total;
    }
}