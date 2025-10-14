package calculator.interfaces.adapter.inbound;

import calculator.application.port.inbound.CalculateUseCase;
import calculator.application.port.inbound.DelimiterParserUseCase;
import calculator.application.port.inbound.NumericDataMapperUseCase;
import calculator.interfaces.adapter.outbound.CalculatorView;

import java.util.List;

public class CalculatorController {
    private final DelimiterParserUseCase delimiterParserUseCase;
    private final NumericDataMapperUseCase numericDataMapperUseCase;
    private final CalculateUseCase calculateUseCase;
    private final RequestReader reader;
    private final CalculatorView view;

    public CalculatorController(DelimiterParserUseCase delimiterParserUseCase, NumericDataMapperUseCase numericDataMapperUseCase, CalculateUseCase calculateUseCase, RequestReader reader, CalculatorView view) {
        this.delimiterParserUseCase = delimiterParserUseCase;
        this.numericDataMapperUseCase = numericDataMapperUseCase;
        this.calculateUseCase = calculateUseCase;
        this.reader = reader;
        this.view = view;
    }

    public void run() {
        String prompt = reader.prompt();
        List<String> delimiterParseData = delimiterParserUseCase.toParse(prompt);
        List<Integer> numericData = numericDataMapperUseCase.toNumericData(delimiterParseData);
        int result = calculateUseCase.sum(numericData);
        view.display(result);
    }
}
