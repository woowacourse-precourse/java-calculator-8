package calculator.view;

import calculator.domain.NumberValue;

public interface OutputView {
    void printAddInfoGuidance();

    void printResultInfoGuidance(NumberValue numberValue);
}
