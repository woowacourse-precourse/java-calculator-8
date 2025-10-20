package calculator.exception;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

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

public class NullCalculatorExceptionTest extends NsTest {
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
    @Test
    @DisplayName("PlusCalculator클래스에서 인스턴스가 존재하는지 테스트한다.")
    public void testNullCalculatorExceptionOfPlusCalculator(){
        PlusCalculator plusCalculator = new PlusCalculator(null, null, null);
        assertSimpleTest(() ->
                assertThatExceptionOfType(NullCalculatorException.class)
                        .isThrownBy(() -> plusCalculator.validateNullCalculatorException(null))

        );
    }

    @Test
    @DisplayName("CalculatorService클래스에서 인스턴스가 존재하는지 테스트한다.")
    public void testNullCalculatorExceptionOfCalculatorService(){
        Map<String, PlusStrategy> operations = new HashMap<>();
        CalculatorService calculatorService=new CalculatorService(operations);
        PlusCalculator calculator = new PlusCalculator(null,null,null) {

            public String takeSeparator() {
                return null;
            }

            public String takeCustomSeparator() {
                return null;
            }

            public String takeMixType() {
                return null;
            }
        };

        List<PlusCalculator> plusCalculatorList=List.of(calculator);
        assertSimpleTest(() ->
        assertThatExceptionOfType(NullCalculatorException.class)
                .isThrownBy(() -> calculatorService.validateNullCalculatorList(null)
                ));
    }
}
