package calculator.Controller;

import calculator.service.CalculateService;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.math.BigDecimal;

public final class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;
    private final CalculateService calculateService;

    public CalculatorController(
            final InputView inputView,
            final OutputView outputView,
            final CalculateService calculateService
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.calculateService = calculateService;
    }

    public void run() {
        final String raw = inputView.readInput().trim();
        final BigDecimal result = calculateService.calculate(raw); // 여기서 음수면 IAE 발생 → 그대로 전파
        outputView.printResultOutput(result);
    }
}
