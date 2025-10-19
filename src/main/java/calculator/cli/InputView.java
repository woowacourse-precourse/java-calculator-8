package calculator.cli;

import calculator.application.AddRequest;

public interface InputView {
    AddRequest readRequest();
}
