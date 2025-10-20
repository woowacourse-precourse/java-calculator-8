package calculator;

import calculator.domain.PlusCalculator;
import calculator.exception.SpecialTextExceptionTest;
import calculator.service.CalculatorService;
import calculator.service.strategy.PlusStrategy;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.HashMap;
import java.util.Map;
import org.assertj.core.api.NotThrownAssert;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;


class ApplicationTest extends NsTest {

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("Application의 main()이 예외 없이 실행되는지 확인한다.")
    public void testApplicationMainRuns() {

        String simulatedInput = "1\n1,2:3\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput.getBytes()));


        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        // main() 실행 테스트
        assertDoesNotThrow(() -> Application.main(new String[]{}));

        String output = outContent.toString();
        System.setOut(System.out);
    }

}
