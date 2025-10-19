package calculator.domain;

import calculator.divider.InputDivider;

public class Input {
    public String value;

    public Input(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void updateValue() {
        int customDelimiterIndex = value.indexOf("\\n");
        if (customDelimiterIndex == -1) {
            return;
        }
        value = InputDivider.divideByIndex(customDelimiterIndex + 2, value);
    }
}
