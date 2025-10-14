package calculator.bootstrap;

import calculator.interfaces.adapter.inbound.CalculatorController;
import calculator.interfaces.adapter.inbound.ConsoleRequestReader;
import calculator.interfaces.adapter.inbound.RequestReader;
import calculator.interfaces.adapter.outbound.CalculatorView;

public class AppConfig {
    private static final RequestReader reader = new ConsoleRequestReader();
    private static final CalculatorView view = new CalculatorView();


    public static CalculatorController calculatorController() {
        return new CalculatorController(reader, view);
    }
}
