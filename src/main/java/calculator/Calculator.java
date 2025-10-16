package calculator;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private final List<NumberValue> numberValues;

    public Calculator(List<NumberValue> numberValues) {
        this.numberValues = new ArrayList<>(numberValues);
    }

    public NumberValue addAll() {
        NumberValue numberValue = new NumberValue();
        for (NumberValue nv : numberValues) {
            numberValue = numberValue.add(nv);
        }
        return numberValue;
    }

}
