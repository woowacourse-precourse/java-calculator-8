package calculator.application;

import calculator.config.AppConfig;
import calculator.service.CalculatorService;

public class CalculateApplication {

    private final Printer printer;
    private final Reader reader;

    public CalculateApplication(AppConfig appConfig) {
        this.printer = appConfig.printer();
        this.reader = appConfig.reader();
    }

    public void run() {
        printer.print("덧셈할 문자열을 입력해 주세요.");
        String origin = reader.read();
        CalculatorService calculatorService = new CalculatorService(origin);
        calculatorService.saveCustomDelimiters();
        calculatorService.saveNumbers();
        if (calculatorService.isHaveCustomDelimiter()) {
            calculatorService.updateInput();
        }
        printer.print("결과 : " + calculatorService.getSumOfNumbers());
    }
}
