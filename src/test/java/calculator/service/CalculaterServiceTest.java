package calculator.service;

import static calculator.service.strategy.OperationType.PLUS;
import static java.util.stream.Collectors.toList;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import calculator.Application;
import calculator.domain.PlusCalculator;
import calculator.service.strategy.OperationType;
import calculator.service.strategy.PlusStrategy;
import calculator.service.strategy.SumStrategy;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculaterServiceTest extends NsTest {
    CalculatorService calculatorService;
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @BeforeEach
    void setUp() {
        calculatorService =new CalculatorService(new HashMap<>());
        calculatorService.initialize(); // 꼭 초기화 호출!
    }
    @Test
    void testInitialize() {
        Map<String, PlusStrategy> operations = new HashMap<>();
        CalculatorService calculatorService = new CalculatorService(operations); // 내부에서 맵 생성하는 생성자 필요
        calculatorService.initialize();

        PlusStrategy strategy = calculatorService.takeStrategy("PLUS");
        List<Integer> numbers = Arrays.asList(5, 5, 5);
        int result = strategy.apply(numbers);

        assertEquals(15, result);
    }

    @Test
    @DisplayName("복잡한 계산을 하는지 테스트를 한다.")
    public void testCalculateOfMultiple() {
        PlusCalculator plus = new PlusCalculator(",:", "//;\\n", ",://;\\n");
        String mixType = "3;5:7:3;5;1;\n1";
        String normalText = plus.realizeCalculatorBetweenThreeStyles(mixType);

        Map<String, PlusStrategy> operations = new HashMap<>();
        CalculatorService calculatorService = new CalculatorService(operations);
        List<Integer> expected = Arrays.asList(3, 5, 7, 3, 5, 1, 1);

        assertThat(calculatorService.calculateOFMultiple(mixType)).isEqualTo(expected);
    }

    @Test
    @DisplayName("CalculateService에서 간단한 계산 테스트를 한다.")
    public void testCalculateOfCalculatorService() {
        PlusCalculator plus = new PlusCalculator("3,5:7", "3;5;1\n1", "3,5:7:3;5;1;\n1");
        String mixType = "3,5:7:3;5;1;\n1";
        String normalText = plus.realizeCalculatorBetweenThreeStyles(mixType);
        String[] tokens = normalText.split("\\+");

        List<Integer> multipleNumber = Arrays.stream(tokens)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        int sum = multipleNumber.stream().mapToInt(Integer::intValue).sum();
        Map<String, PlusStrategy> operations = new HashMap<>();
        CalculatorService calculatorService = new CalculatorService(operations);

        assertThat(calculatorService.calculate(multipleNumber, plus)).isEqualTo(25);
    }

    @Test
    @DisplayName("CalculateService에서 계산기 문자열을 숫자를 뽑아내는 테스트를 한다.")
    public void testExtractNumbers() {
        PlusCalculator plus = new PlusCalculator("3,5:7", "3;5;1\n1", "3,5:7:3;5;1;\n1");
        CalculatorService calculatorService = new CalculatorService(new HashMap<>());

        List<Integer> multipleNumber = calculatorService.extractNumbers(plus);
        int sum = multipleNumber.stream().mapToInt(Integer::intValue).sum();

        assertThat(sum).isEqualTo(50);
    }

    @Test
    @DisplayName("더하기 문자열을 더하기 연산으로 뽑아내는 테스트를 한다.")
    public void testExtractFromPlusStrings() {
        PlusCalculator plus = new PlusCalculator("3,5:7", "3;5;1\n1", "3,5:7:3;5;1;\n1");
        CalculatorService calculatorService = new CalculatorService(new HashMap<>());

        List<String> operators = new ArrayList<>();
        PlusStrategy plus1 = apply -> apply.stream().reduce(0, Integer::sum);
        String express = "1,3+5:8|1";
        Matcher operatorsSign = Pattern.compile("[+]").matcher(express);
        while (operatorsSign.find()) {
            operators.add(operatorsSign.group());
        }

        int expectedResult = 18;
        List<Integer> operands = List.of(1, 3, 5, 8, 1);
        int result = plus1.apply(operands);
        operators = calculatorService.extractFromPlusStrings(express);

        assertThat(operators).contains("+");
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    @DisplayName("구분자,소비자구분자,혼합타입을 인식시키는 테스트를 한다.")
    public void testFigureOutFromSeparatorAndCustomSeparatorWithMixType() {
        PlusCalculator plus = new PlusCalculator("3,5:7", "//3;5;1\n1", "3,5:7:3;5;1;\n1");
        CalculatorService calculatorService = new CalculatorService(new HashMap<>());

        String[] separatorTokens = {",", ":"};
        String[] customTokens = {"//", ";", "\\n"};
        String[] mixedTokens = {",", ":", "//", ";", "\\n"};

        String allSeparators = Stream.of(separatorTokens, customTokens, mixedTokens)
                .flatMap(Arrays::stream)
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));

        List<Integer> threeTypes = calculatorService.figureOutFromSeparatorAndCustomSeparatorWithMixType(allSeparators,
                plus);

        assertThat(threeTypes).containsExactly(3, 5, 7, 3, 5, 5, 7, 3, 5, 1);
        assertThat(threeTypes).contains(7);
    }

    @Test
    @DisplayName("문자열을 숫자로 바꾸는 테스트를 한다.")
    public void testChangeToNumberFromString() {
        PlusCalculator plus = new PlusCalculator("3,5:7", "//3;5;1\n1", "3,5:7:3;5;1;\n1");
        CalculatorService calculatorService = new CalculatorService(new HashMap<>());
        String all = plus.takeAll();
        List<PlusCalculator> values = List.of(plus);

        List<Integer> threeTypes = calculatorService.changeToNumberFromString(all, values);
        int sum = threeTypes.stream().mapToInt(Integer::intValue).sum();
        assertThat(sum).isEqualTo(45);
        assertThat(threeTypes).contains(7);
        assertThat(threeTypes).containsExactly(3, 5, 7, 3, 5, 5, 7, 3, 5, 1, 1);

    }


    @Test
    @DisplayName("PlusCalculator를 처리하고 리스트에 추가하는 테스트한다.")
    public void testProcessCalculatorOrder() {

        PlusCalculator plusCalculator = new PlusCalculator("3+5", "2+2", "1+1");
        List<PlusCalculator> plusCalculators = new ArrayList<>();
        CalculatorService calculatorService = new CalculatorService(new HashMap<>());


        List<PlusCalculator> result = calculatorService.processCalculatorOrder(plusCalculators, plusCalculator);


        assertThat(result).hasSize(1);
        assertThat(result.get(0)).isEqualTo(plusCalculator);
    }
}

