package calculator.interfaces.adapter.inbound;

import calculator.interfaces.adapter.outbound.CalculatorView;

public class CalculatorController {
    private final RequestReader reader;
    private final CalculatorView view;

    public CalculatorController(RequestReader reader, CalculatorView view) {
        this.reader = reader;
        this.view = view;
    }

    public void run() {

    }
}
