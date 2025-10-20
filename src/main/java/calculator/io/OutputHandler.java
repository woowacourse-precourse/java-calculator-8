package calculator.io;

import static java.util.stream.Collectors.toList;

import calculator.domain.PlusCalculator;
import calculator.service.CalculatorService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OutputHandler {
    private final InputHandler inputHandler;
    private List<Integer> changeToNumber;
    private CalculatorService calculatorService;

    public OutputHandler(InputHandler inputHandler, CalculatorService calculatorService) {
        this.inputHandler = inputHandler;
        this.calculatorService = calculatorService;
    }

    public String showCalculatorInput(List<Integer> numbers) {
        String input = inputHandler.takeCalculatorFromUser();
        return input;
    }

    public int displayResultOfSimpleCalculate(String input) {
        List<Integer> numbers = new ArrayList<>();
        List<PlusCalculator> plusCalculators = new ArrayList<>();
        PlusCalculator plus = new PlusCalculator(",:", "//;\\n", ",://;\\n");
        plusCalculators.add(plus);

        int total = plusCalculators.stream()
                .mapToInt(p -> p.calculateOfSimple(input))
                .sum();

        System.out.println("간단한 계산 결과 : " + total);
        return total;
    }

    public List<Integer> displayResultOfMultipleCalculate(String insert) {
        return Arrays.stream(insert.split("[,:;\\n]+"))
                .map(String::trim)
                .filter(s -> s.matches("\\d+"))
                .map(Integer::parseInt)
                .collect(toList());
    }

}
