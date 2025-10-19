package calculator.common;

import calculator.domain.AddCalculator;
import calculator.port.in.Parser;
import java.util.List;

public class DispatcherHandler {
    private final CustomConsole customConsole;
    private final Parser parser;
    private final AddCalculator addCalculator;

    public DispatcherHandler(CustomConsole customConsole, Parser parser, AddCalculator addCalculator) {
        this.customConsole = customConsole;
        this.parser = parser;
        this.addCalculator = addCalculator;
    }

    public void handle() {
        List<Long> numbers = parser.parseLongs(readLine());
        long sum = addCalculator.sum(numbers);
        System.out.printf("결과 : %d%n", sum);
    }

    private String readLine() {
        try (customConsole){
            return customConsole.readLine();
        }
    }
}
