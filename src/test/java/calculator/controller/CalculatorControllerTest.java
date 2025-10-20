package calculator.controller;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import calculator.Application;
import calculator.io.InputHandler;
import calculator.io.InputReader;
import calculator.io.OutputHandler;
import calculator.service.CalculatorService;
import calculator.service.strategy.PlusStrategy;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculatorControllerTest extends NsTest implements InputReader {
    Map<String, PlusStrategy> plusOperators = new HashMap<>();
    CalculatorService calculatorService = new CalculatorService(plusOperators);
    InputReader inputReader=new InputReader() {
        @Override
        public String readLine() {
            return SCANNER.nextLine();
        }
    };
  InputHandler inputHandler=new InputHandler( calculatorService,inputReader);
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    private final Scanner SCANNER;

    public CalculatorControllerTest() {
        this.SCANNER = new Scanner(System.in);
    }

    public String readLine() {
        return SCANNER.nextLine();
    }

    @Test
    @DisplayName("계산기 작동을 테스트한다.")
    public void testRun() {
        String simulatedInput = "1\n1,2:3\n"; // 첫 줄: 계산기 선택, 두 번째 줄: 계산식
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        Scanner scanner = new Scanner(System.in);
        InputReader reader = scanner::nextLine;

        CalculatorService calculatorService = new CalculatorService(new HashMap<>());
        calculatorService.initialize();

        InputHandler handler = new InputHandler(calculatorService, reader);

        assertDoesNotThrow(handler::selectionCalculatorBetweenTwoTypes);
    }


    @Test
    @DisplayName("구분자,사용자구분자,혼합방식을 추가하는 테스트를 한다.")
    public void testAddSeparatorOrCustomSignWithMixTypeFromUserInput() {
        Map<String, PlusStrategy> plusOperators = new HashMap<>();
    }
}
