package calculator.io;

import calculator.Application;
import calculator.service.CalculatorService;
import calculator.service.strategy.PlusStrategy;
import calculator.service.strategy.SumStrategy;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;


public class InputHandlerTest extends NsTest implements InputReader {

    Map<String, PlusStrategy> operations = new HashMap<>();
    CalculatorService calculatorService;
    {
        operations.put("+", new SumStrategy());
        calculatorService = new CalculatorService(operations);
    }
    private final Scanner SCANNER;

    public InputHandlerTest() {
        this.SCANNER = new Scanner(System.in);
    }

    public String readLine() {
        return SCANNER.nextLine();
    }

    @BeforeEach
    void setUp1() {
        String separatorInput = "2,3:1";
        System.setIn(new ByteArrayInputStream(separatorInput.getBytes()));
    }

    @BeforeEach
    void setUp2() {
        String customerInput = "//2;4;\\n1";
        System.setIn(new ByteArrayInputStream(customerInput.getBytes()));
    }

    @BeforeEach
    void setUp3() {
        String mixTypeInput = "2,3:1,//2;4;\\n1";
        System.setIn(new ByteArrayInputStream(mixTypeInput.getBytes()));
    }

    @BeforeEach
    void setUp4() {
        String simulatedInput = "1\n1+2+3\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));
    }

    @BeforeEach
    void setUp5() {
        String longInput = "2\n3,2:3;1\n";
        System.setIn(new ByteArrayInputStream(longInput.getBytes()));
    }

    @Test
    @DisplayName("Separator 입력값을 테스트한다.")
    public void testSeparatorInput() {
        String separatorInput = "2,3:1";
        System.setIn(new ByteArrayInputStream(separatorInput.getBytes()));

        InputHandlerTest testReader = new InputHandlerTest();
        InputHandler inputHandler = new InputHandler(calculatorService, testReader);
        String insert = inputHandler.takeCalculatorFromUser();

        assertThat(insert).isEqualTo(separatorInput);
    }

    @Test
    @DisplayName("CustomerSeparator 입력값을 테스트한다.")
    public void testCustomerSeparatorInput() {
        String customerInput = "//2;4;\\n1";
        System.setIn(new ByteArrayInputStream(customerInput.getBytes()));

        InputHandlerTest testReader = new InputHandlerTest();
        InputHandler inputHandler = new InputHandler(calculatorService, testReader);
        String insert = inputHandler.takeCalculatorFromUser();

        assertThat(insert).isEqualTo(customerInput);
    }

    @Test
    @DisplayName("MixedInput 입력값을 테스트한다.")
    public void testMixedInput() {
        String mixTypeInput = "2,3:1,//2;4;\\n1";
        System.setIn(new ByteArrayInputStream(mixTypeInput.getBytes()));

        InputHandlerTest testReader = new InputHandlerTest();
        InputHandler inputHandler = new InputHandler(calculatorService, testReader);
        String insert = inputHandler.takeCalculatorFromUser();

        assertThat(insert).isEqualTo(mixTypeInput);
    }

    @Test
    @DisplayName("간단한 계산은 1을 입력하는 테스트한다.")
    public void testSelectionSimpleCalculator() {
        String simulatedInput = "1\n1,2:3\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        InputHandlerTest testReader = new InputHandlerTest();
        InputHandler inputHandler = new InputHandler(calculatorService, testReader);
        inputHandler.selectionCalculatorBetweenTwoTypes();

        String output = outContent.toString();
        assertThat(output).contains("간단한 계산 결과 : 6");

    }



    @Test
    @DisplayName("복잡한 계산을 2를 입력하는 테스트한다.")
    public void testSelectionLongCalculator() {
        String longInput = "2\n3,2:3;1\n";
        System.setIn(new ByteArrayInputStream(longInput.getBytes()));

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        InputHandlerTest testReader = new InputHandlerTest();
        InputHandler inputHandler = new InputHandler(calculatorService, testReader);
        inputHandler.selectionCalculatorBetweenTwoTypes();

        String output = outContent.toString();
        assertThat(output).contains("복잡한 계산 결과 : 9");
    }

    @AfterEach
    void resetInput() {
        System.setIn(System.in);
    }

    @Override
    protected void runMain() {
        Application.main(new String[]{});
    }
}

