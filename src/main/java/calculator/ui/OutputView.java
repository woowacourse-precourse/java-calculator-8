package calculator.ui;

import calculator.NumberValue;

public interface OutputView {
    void printAddInfoGuidance();

    void printResultInfoGuidance(NumberValue numberValue);
}
