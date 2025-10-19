package calculator.Controller;

import calculator.service.CalculateService;
import calculator.view.ExceptionView;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.math.BigDecimal;

public final class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;
    private final ExceptionView exceptionView;
    private final CalculateService calculateService;

    public CalculatorController(
            final InputView inputView,
            final OutputView outputView,
            final ExceptionView exceptionView,
            final CalculateService calculateService
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.exceptionView = exceptionView;
        this.calculateService = calculateService;
    }
    
    public void run() {
        try {
            final String raw = inputView.readInput().trim();
            final BigDecimal result = calculateService.calculate(raw);
            outputView.printResultOutput(result);
        } catch (IllegalArgumentException e) {
            exceptionView.printExceptionOutput(e.getMessage());
        } catch (RuntimeException e) {
            exceptionView.printExceptionOutput("알 수 없는 오류가 발생했습니다.");
        }
    }
}
