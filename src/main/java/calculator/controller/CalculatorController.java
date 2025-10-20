package calculator.controller;


import calculator.domain.PlusCalculator;
import calculator.io.InputHandler;
import calculator.io.OutputHandler;
import calculator.service.CalculatorService;
import calculator.service.evaluatePosfix.PostFixCalculator;
import calculator.service.strategy.OperationType;
import calculator.service.strategy.PlusStrategy;
import calculator.start_configuration.CalculatorRunnable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CalculatorController implements CalculatorRunnable {


    private Map<String, PlusStrategy> plusOperators = new HashMap<>();
    private CalculatorService calculatorService = new CalculatorService(plusOperators);
    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;

    public CalculatorController(CalculatorService calculatorService, InputHandler inputHandler,
                                OutputHandler outputHandler) {
        this.calculatorService = calculatorService;
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
    }

    @Override
    public void run() {
        inputHandler.selectionCalculatorBetweenTwoTypes();
    }


    public CalculatorService takeCalculateService() {
        return calculatorService;
    }

    public void addSeparatorOrCustomSignWithMixTypeFromUserInput(List<PlusCalculator> calculators) {
        Map<String, OperationType> plusOperators = calculators.stream()
                .flatMap(plus -> Stream.of(
                        Map.entry(plus.takeSeparator(), OperationType.PLUS)
                ))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e, r) -> e));
    }

    public Map<String, Integer> makeCalculatorOfPlus(String userInput, int number) {
        Map<String, Integer> numberMap = new HashMap<>();
        numberMap.put(userInput, number);
        return new HashMap<>(numberMap);
    }

    public Map<String, Integer> calculatePlusList(List<PlusCalculator> plusCalculators) {
        PlusCalculator plus = new PlusCalculator(",:", "//;\\n", ",://;\\n");

        return plusCalculators.stream()
                .filter(Objects::nonNull)
                .map(calc -> {
                    String key = extractValidKey(calc);
                    String expression = calc.realizeCalculatorBetweenThreeStyles(key);
                    int value = PostFixCalculator.evaluatePostfix(PostFixCalculator.infixToPostfix(expression));
                    return Map.entry(key, value);
                })

                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        Integer::sum
                ));
    }

    private String extractValidKey(PlusCalculator plus) {
        return Stream.of(
                        plus.takeSeparator(),
                        plus.takeCustomSeparator(),
                        plus.takeMixType()
                )
                .filter(operator -> operator != null && !operator.isBlank())
                .findFirst()
                .orElse("UNKNOWN");
    }

}
