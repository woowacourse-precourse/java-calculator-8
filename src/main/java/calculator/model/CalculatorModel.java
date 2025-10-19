package calculator.model;

import calculator.constant.CalculatorConstants;
import java.math.BigDecimal;
import java.util.List;

public class CalculatorModel {
    public BigDecimal add(List<BigDecimal> numbers) {
        BigDecimal result = BigDecimal.ZERO;
        for (BigDecimal number : numbers) {
            if (isOverLimit(number)) {
                result = result.add(number);
            }
        }
        return result;
    }

    private boolean isOverLimit(BigDecimal number) {
        if (number.precision() > CalculatorConstants.MAX_NUMBER_LENGTH) {
            throw new IllegalArgumentException("계산기의 허용 자리수를 초과하였습니다.");
        }
        return true;
    }
}
