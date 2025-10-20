package calculator.exception;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.Application;
import calculator.domain.PlusCalculator;
import calculator.io.InputHandler;
import calculator.io.InputHandlerTest;
import calculator.io.InputReader;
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
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class InvalidNumberExceptionTest extends NsTest implements InputReader {
    Map<String, PlusStrategy> operations = new HashMap<>();
    CalculatorService calculatorService;
    private final Scanner SCANNER;

    public InvalidNumberExceptionTest() {
        this.SCANNER = new Scanner(System.in);
        operations.put("+", new SumStrategy());
        calculatorService = new CalculatorService(operations);
    }

    public String readLine() {
        return SCANNER.nextLine();
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("간단한계산기와 복잡한계산기 선택에 대한 테스트한다.")
    public void testInvalidNumberOfPlusCalculator() {
        String simulatedInput = "3\n3";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        InputHandlerTest testReader = new InputHandlerTest();
        InputHandler inputHandler = new InputHandler(calculatorService, testReader);

        assertThatExceptionOfType(InvalidNumberException.class)
                .isThrownBy(() -> inputHandler.selectionCalculatorBetweenTwoTypes()
                );
    }

}
