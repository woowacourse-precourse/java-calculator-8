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

public class SpecialTextExceptionTest extends NsTest {
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("PlusCalculator에서 구분자를 테스트한다.")
    public void testSpecialTextExceptionOfPlusCalculator(){
        Map<String, PlusStrategy> operations = new HashMap<>();
        CalculatorService calculatorService = new CalculatorService(operations);
        PlusCalculator plusCalculator = new PlusCalculator("123", "456", "3972");

        assertSimpleTest(() ->
                assertThatExceptionOfType(SpecialTextException.class)
                        .isThrownBy(() -> plusCalculator.validateSpecialText(plusCalculator))
                        .withMessageContaining("잘못된 구분자입니다.")
        );
    }

    @Test
    @DisplayName("CalculatorService에서 구분자를 테스트한다.")
    public void testSpecialTextExceptionOfCalculatorService(){
        Map<String, PlusStrategy> operations = new HashMap<>();
        CalculatorService calculatorService=new CalculatorService(operations);
        PlusCalculator calculator = new PlusCalculator("%!*","@&#","%!*@&#") {

            public String takeSeparator() {
                return "%!*";
            }

            public String takeCustomSeparator() {
                return "@&#";
            }

            public String takeMixType() {
                return "%!*@&#";
            }
        };

        List<PlusCalculator> plusCalculatorList=List.of(calculator);
        assertSimpleTest(() ->
        assertThatExceptionOfType(SpecialTextException.class)
                .isThrownBy(() -> calculatorService.validateSpecialTextList(plusCalculatorList)
                ));
    }
}
