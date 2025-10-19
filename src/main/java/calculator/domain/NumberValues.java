package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class NumberValues {
    private final List<NumberValue> numberValues;

    public NumberValues(List<NumberValue> numberValues) {
        this.numberValues = new ArrayList<>(numberValues);
    }

    public NumberValue addAll() {
        return numberValues.stream().reduce(new NumberValue(), NumberValue::add);
    }

}
