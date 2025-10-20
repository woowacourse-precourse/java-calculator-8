package calculator.service;

import static java.util.stream.Collectors.toList;
import static org.assertj.core.api.InstanceOfAssertFactories.map;
import static org.junit.platform.commons.util.StringUtils.isBlank;

import calculator.domain.PlusCalculator;
import calculator.exception.BlankSeparatorException;
import calculator.exception.EmptyInputException;
import calculator.exception.ErrorCode;
import calculator.exception.NullCalculatorException;
import calculator.exception.PositiveNumberException;
import calculator.exception.SpecialTextException;
import calculator.service.evaluatePosfix.PostFixCalculator;
import calculator.service.strategy.PlusStrategy;
import calculator.service.strategy.SumStrategy;
import calculator.start_configuration.CalculatorInitializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class CalculatorService implements CalculatorInitializable {

    private Map<String, PlusStrategy> operations = new HashMap<>();

    public CalculatorService(Map<String, PlusStrategy> operations) {
        this.operations = operations;

    }

    @Override
    public void initialize() {
        Map<String, PlusStrategy> operations = new HashMap<>();
        operations.put("PLUS", new SumStrategy());
        this.operations = operations;
    }

    public void registerStrategy(List<String> userInputs, PlusStrategy plus) {
        for (String insert : userInputs) {
            operations.put(insert, plus);
        }
    }


    public PlusStrategy takeStrategy(String separator) {
        return operations.get(separator);
    }

    public List<Integer> calculateOFMultiple(String input) {
        PlusCalculator plus = new PlusCalculator(",:", "//;\\n", ",://;\\n");
        String normalText = plus.realizeCalculatorBetweenThreeStyles(input);
        String[] tokens = normalText.split("\\+");

        return Arrays.stream(tokens)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .collect(toList());
    }

    public int calculate(List<Integer> plusFunctions, PlusCalculator plusCalculator)
            throws NullPointerException {
        return plusFunctions.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }


    public List<Integer> extractNumbers(PlusCalculator plusCalculator) {
        List<Integer> numbers = new ArrayList<>();
        Matcher numberSign1 = Pattern.compile("\\d+").matcher(plusCalculator.takeSeparator());
        Matcher numberSign2 = Pattern.compile("\\d+").matcher(plusCalculator.takeCustomSeparator());
        Matcher numberSign3 = Pattern.compile("\\d+").matcher(plusCalculator.takeMixType());

        while (numberSign1.find()) {
            numbers.add(Integer.parseInt(numberSign1.group()));
        }
        while(numberSign2.find()) {
            numbers.add(Integer.parseInt(numberSign2.group()));
        }
        while(numberSign3.find()){
            numbers.add(Integer.parseInt(numberSign3.group()));
        }
        return numbers;
    }

    public List<String> extractFromPlusStrings(String calculatorSign) {
        List<String> operators = new ArrayList<>();
        Matcher operatorsSign = Pattern.compile("[+]").matcher(calculatorSign);
        while (operatorsSign.find()) {
            operators.add(operatorsSign.group());
        }
        return operators;
    }

    public List<Integer> figureOutFromSeparatorAndCustomSeparatorWithMixType(String input, PlusCalculator plusCalculator)
            throws NullPointerException {
        String[] separatorTokens = {",", ":"};
        String[] customTokens = {"//", ";", "\\n"};
        String[] mixedTokens = {",", ":", "//", ";", "\\n"};

        String allSeparators = Stream.of(separatorTokens, customTokens, mixedTokens)
                .flatMap(Arrays::stream)
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));

        String input1 = plusCalculator.takeAll();

        return Arrays.stream(input1.split(allSeparators))
                .filter(s -> s.matches("\\d+"))
                .map(Integer::parseInt)
                .toList();
//        return changeToNumberFromString(input, List.of(plusCalculator));
    }

    public List<Integer> changeToNumberFromString(String input, List<PlusCalculator> values) {

        Set<String> separators = values.stream()
                .flatMap(config -> Stream.of(
                        config.takeSeparator(),
                        config.takeCustomSeparator(),
                        config.takeMixType()
                ))
                .filter(Objects::nonNull)
                .flatMap(s -> Arrays.stream(s.split("\\d+"))) // 숫자 기준으로 구분자 추출
                .filter(s -> !s.isBlank())
                .map(Pattern::quote)
                .collect(Collectors.toSet());

        String regex = String.join("|", separators);
        // 2. input 문자열을 위 정규식으로 split해서 숫자만 추출
        return Arrays.stream(input.split(regex))
                .filter(s -> s.matches("\\d+"))
                .map(Integer::parseInt)
                .toList();

    }

    public List<PlusCalculator> processCalculatorOrder(List<PlusCalculator> plusCalculators,
                                                       PlusCalculator plusCalculator) {
        List<Integer> calculate = extractNumbers(plusCalculator);
        List<String> postfix1 = PostFixCalculator.infixToPostfix(plusCalculator.takeSeparator());
        List<String> postfix2 = PostFixCalculator.infixToPostfix(plusCalculator.takeCustomSeparator());
        List<String> postfix3 = PostFixCalculator.infixToPostfix(plusCalculator.takeMixType());

        int result1 = PostFixCalculator.evaluatePostfix(postfix1);
        int result2 = PostFixCalculator.evaluatePostfix(postfix2);
        int result3 = PostFixCalculator.evaluatePostfix(postfix3);
        plusCalculators.add(plusCalculator);

        return plusCalculators;
    }

    public void validateEmptyList(List<PlusCalculator> plusCalculators) {
        boolean hasEmptyList = plusCalculators.stream()
                .anyMatch(plus -> isInvalid(plus));
        if (hasEmptyList) {
            throw new EmptyInputException(ErrorCode.BLANK_SEPARATOR);
        }

    }

    private boolean isInvalid(PlusCalculator plus) {
        if (plus == null) {
            return true;
        }

        return isBlank(plus.takeSeparator()) ||
                isBlank(plus.takeCustomSeparator()) ||
                isBlank(plus.takeMixType());
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public void validateNullCalculatorList(List<PlusCalculator> plusCalculators) {
        if (plusCalculators == null || plusCalculators.stream().anyMatch(calc -> calc == null)) {
            throw new NullCalculatorException(ErrorCode.NULL_CALCULATOR);
        }
    }

    public void validatePositiveNumberList(List<Integer> numbers) {
        boolean hasPositiveNumber = numbers.stream()
                .anyMatch(num -> num <= 0);
        if (hasPositiveNumber) {
            throw new PositiveNumberException(ErrorCode.NEGATIVE_NUMBER);
        }
    }

    public void validateSpecialTextList(List<PlusCalculator> plusCalculators) {
        boolean hasSpecialText = plusCalculators.stream()
                .filter(Objects::nonNull)
                .anyMatch(config ->
                        config.takeSeparator().contains("%!*") ||
                                config.takeCustomSeparator().contains("@&#") ||
                                config.takeMixType().contains("%!*@&#"));
        if (hasSpecialText) {
            throw new SpecialTextException(ErrorCode.INVALID_SEPARATOR);
        }

    }

    public void validateBlankSpeparatorList(List<PlusCalculator> plusCalculators) {
        boolean hasBlankSeparator = plusCalculators.stream()
                .filter(Objects::nonNull)
                .anyMatch(config ->
                        "  ".equals(config.takeSeparator()) ||
                                "  ".equals(config.takeCustomSeparator()) ||
                                "  ".equals(config.takeMixType()));

        if (hasBlankSeparator) {
            throw new BlankSeparatorException(ErrorCode.BLANK_SEPARATOR);

        }
    }
}