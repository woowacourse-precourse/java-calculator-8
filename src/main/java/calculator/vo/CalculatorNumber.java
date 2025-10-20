package calculator.vo;

import java.util.Objects;

public class CalculatorNumber {

    private final Integer value;

    public CalculatorNumber(String value) {
       this(parseToInteger(value));
    }

    public CalculatorNumber(Integer value) {
        validateNonNegative(value);
        this.value = value;
    }

    public CalculatorNumber add(CalculatorNumber other) {
        return new CalculatorNumber(this.value + other.value);
    }

    private void validateNonNegative(Integer validateValue) {
        if (validateValue < 0) {
            throw new IllegalArgumentException(
                    String.format("[%s] 양의 정수를 입력하시오.", validateValue.toString())
            );
        }
    }

    private static Integer parseToInteger(String value) {
        if(value.isEmpty()) {
            return 0;
        }

        try {
            return Integer.valueOf(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    String.format("[%s] 올바르지 못한 문자열입니다.", value)
            );
        }
    }

    @Override
    public boolean equals(Object obj) {
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
        CalculatorNumber calculatorNumber = (CalculatorNumber) obj;
        return Objects.equals(value, calculatorNumber.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }

}
