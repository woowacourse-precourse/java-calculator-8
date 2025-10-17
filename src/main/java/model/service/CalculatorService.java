package model.service;

import java.math.BigDecimal;
import model.domain.Number;
import model.domain.Numbers;


public class CalculatorService {
    private final Numbers values;

    public CalculatorService(Numbers values) {
        this.values = values;
    }

    public Number sum() {
        BigDecimal total = BigDecimal.ZERO;

        for (Number value : values) {
            total = value.addTo(total);
        }

        return new Number(total);
    }
}
