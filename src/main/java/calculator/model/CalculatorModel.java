package calculator.model;

import calculator.constant.CalculatorConstants;
import calculator.error.ErrorType;
import java.math.BigDecimal;
import java.util.List;

public class CalculatorModel {
    public BigDecimal add(List<BigDecimal> numbers) {
        BigDecimal result = BigDecimal.ZERO;
        for (BigDecimal number : numbers) {
            if (isOverLimit(number) && hasNegativeNumber(number)) {
                result = result.add(number);
            }
        }
        return result;
    }

    private boolean isOverLimit(BigDecimal number) {
        if (number.precision() > CalculatorConstants.MAX_NUMBER_LENGTH) {
            throw new IllegalArgumentException(ErrorType.CALCULATOR_OVER_LENGTH_ERROR.getMessage());
        }
        return true;
    }

    private boolean hasNegativeNumber(BigDecimal number) {
        if (number.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(ErrorType.CALCULATOR_NEGATIVE_NUMBER_ERROR.getMessage());
        }
        return true;
    }
}
