package calculator;

public class Calculator {

    private final StringCalculator stringCalculator;

    public Calculator() {
        stringCalculator = new StringCalculator();
    }

    public CalculatorResult sum(PositiveNumbers positiveNumbers) {

        String sum = "0";

        for (String number : positiveNumbers.getValues()) {

            sum = stringCalculator.add(sum, number);
        }
        return CalculatorResult.of(sum);
    }
}
