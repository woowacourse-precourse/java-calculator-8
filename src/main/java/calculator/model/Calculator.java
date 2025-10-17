package calculator.model;

import java.math.BigDecimal;
import java.util.List;

public class Calculator {

    private Calculator() {
    }

    public static BigDecimal add(List<BigDecimal> list) {
        //TODO: list가 빌 때 예외처리 구현
        return list.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
