package calculator.bootstrap;

import calculator.application.port.inbound.CalculateUseCase;
import calculator.application.port.inbound.DelimiterParserUseCase;
import calculator.application.port.inbound.NumericDataMapperUseCase;
import calculator.application.service.CalculatorService;
import calculator.application.service.DelimiterParserService;
import calculator.application.service.NumericDataMapperService;
import calculator.interfaces.adapter.inbound.CalculatorController;
import calculator.interfaces.adapter.inbound.ConsoleRequestReader;
import calculator.interfaces.adapter.inbound.RequestReader;
import calculator.interfaces.adapter.outbound.CalculatorView;

public class AppConfig {
    private static final RequestReader reader = new ConsoleRequestReader();
    private static final CalculatorView view = new CalculatorView();

    // UseCase
    private static final DelimiterParserUseCase delimiterParserUseCase = new DelimiterParserService();
    private static final NumericDataMapperUseCase numericDataMapperUseCase = new NumericDataMapperService();
    private static final CalculateUseCase calculateUseCase = new CalculatorService();


    public static CalculatorController calculatorController() {
        return new CalculatorController(delimiterParserUseCase, numericDataMapperUseCase, calculateUseCase, reader, view);
    }
}
