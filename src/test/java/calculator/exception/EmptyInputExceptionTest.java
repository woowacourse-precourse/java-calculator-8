package calculator.exception;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.Application;
import calculator.domain.PlusCalculator;
import calculator.service.CalculatorService;
import calculator.service.strategy.PlusStrategy;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class EmptyInputExceptionTest extends NsTest {
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("PlusCalculator클래스에서 기본구분자가 비어있는지를 테스트한다.")
    public void testEmptyInputExceptionOfPlusCalculator() {
        PlusCalculator plusCalculator = new PlusCalculator("", "", "");
        assertSimpleTest(() ->
                assertThatThrownBy(() ->
                        plusCalculator.validateEmptyInputException(plusCalculator)
                ).isInstanceOf(EmptyInputException.class)
        );

    }

    @Test
    @DisplayName("CalculatorService클래스에서 구분자가 공백인지를 테스트한다.")
    public void testEmptyInputExceptionOfCalculatorService(){
        Map<String, PlusStrategy> operations = new HashMap<>();
        CalculatorService calculatorService=new CalculatorService(operations);
        PlusCalculator calculator = new PlusCalculator("","","") {

            public String takeSeparator() {
                return ""; // 공백 구분자 → 예외 발생 조건
            }

            public String takeCustomSeparator() {
                return "";
            }

            public String takeMixType() {
                return "";
            }
        };

        List<PlusCalculator> plusCalculatorList=List.of(calculator);
        assertSimpleTest(() ->
                assertThatThrownBy(() ->
                        calculatorService.validateEmptyList(plusCalculatorList)
                ).isInstanceOf(EmptyInputException.class)
        );

    }
}
