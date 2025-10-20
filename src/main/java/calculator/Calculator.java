package calculator;

public class Calculator {
    private final InputValidator validator;

    public Calculator() {
        this.validator = new InputValidator();
    }

    public int sum(String[] numbers) {
        int total = 0;
        for (String number : numbers) {
            int num = Integer.parseInt(number.trim());
            validator.validatePositive(num);
            total += num;
        }
        return total;
    }
}
