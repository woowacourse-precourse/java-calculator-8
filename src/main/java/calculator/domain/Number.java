package calculator.domain;

public class Number {
    private final int number;

    public Number(int number) {
        numberValidate(number);
        this.number = number;
    }

    public static Number from(String textNumber) {
        if (textNumber == null || textNumber.isEmpty()) {
            return new Number(0);
        }

        if (textNumber.isBlank()) {
            throw new IllegalArgumentException("공백이 포함되면 안됩니다.");
        }

        try {
            return new Number(Integer.parseInt(textNumber));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("정수가 아닌 값이 포함되어 있습니다");
        }

    }

    public int getNumber() {
        return number;
    }

    private static void numberValidate(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다.");
        }
    }


}
