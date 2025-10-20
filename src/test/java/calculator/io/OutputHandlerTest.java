package calculator.io;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.Application;
import calculator.service.CalculatorService;
import calculator.service.strategy.PlusStrategy;
import calculator.service.strategy.SumStrategy;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class OutputHandlerTest extends NsTest implements InputReader  {
    @Override
    protected void runMain() {
        Application.main(new String[]{});
    }

    private final Scanner SCANNER;
    Map<String, PlusStrategy> operations = new HashMap<>();
    CalculatorService calculatorService;
    {
        operations.put("+", new SumStrategy());
        calculatorService = new CalculatorService(operations);
    }
    public OutputHandlerTest() {
        this.SCANNER = new Scanner(System.in);
    }

    public String readLine() {
        return SCANNER.nextLine();
    }

    @Test
    @DisplayName("간단한 계산 로직 테스트한다.")
    public void testDisplayResultOFSimpleCalculate() {
        InputHandler inputHandler = new InputHandler(calculatorService);
        OutputHandler outputHandler = new OutputHandler(inputHandler, calculatorService);
        int result = outputHandler.displayResultOfSimpleCalculate("1,2:3");
        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("복잡한 계산 로직 테스트한다.")
    public void testDisplayResultOFMultipleCalculate() {
        InputHandler inputHandler = new InputHandler(calculatorService);
        OutputHandler outputHandler = new OutputHandler(inputHandler, calculatorService);
        List<Integer> result = outputHandler.displayResultOfMultipleCalculate("3;2;3;\n1");
        int result1 = result.stream()
                .mapToInt(Integer::intValue)
                .sum();

        assertThat(result1).isEqualTo(9);
    }
}
