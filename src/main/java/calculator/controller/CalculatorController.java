package calculator.controller;

import calculator.model.StringAddCalculator;
import calculator.view.CalculatorView;

public class CalculatorController {
    private final CalculatorView view = new CalculatorView();
    private final StringAddCalculator model = new StringAddCalculator();

    public void run() {
        String raw = view.inputData();
        int result = model.calculate(raw);
        view.outputData(result);
        view.close(); // 테스트 안정 위해 내부에서 Console.close()는 호출 안 하도록 유지
    }
}
