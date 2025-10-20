package calculator.exception;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import calculator.Application;
import calculator.domain.PlusCalculator;
import calculator.service.CalculatorService;
import calculator.service.strategy.PlusStrategy;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class BlankSeparatorExceptionTest extends NsTest {
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("PlusCalculator클래스에서 기본구분자가 공백인지를 테스트한다.")
    public void BlankSeparatorExceptionTestOfPlusCalculator(){
        PlusCalculator plusCalculator = new PlusCalculator(" ", "  ", "  ");
        assertSimpleTest(() ->
                assertThatExceptionOfType(BlankSeparatorException.class)
                        .isThrownBy(() -> plusCalculator.validateBlankSeparatorException(plusCalculator))
                        .withMessageContaining("구분자가 공백입니다.")
        );

    }

    @Test
    @DisplayName("CalculatorService클래스에서 구분자가 공백인지를 테스트한다.")
    public void BlankSeparatorExceptionTestOfCalculatorService(){
        Map<String, PlusStrategy> operations = new HashMap<>();
        CalculatorService calculatorService=new CalculatorService(operations);
        PlusCalculator calculator = new PlusCalculator(" "," "," ") {

            public String takeSeparator() {
                return "  "; // 공백 구분자 → 예외 발생 조건
            }

            public String takeCustomSeparator() {
                return " ";
            }

            public String takeMixType() {
                return " ";
            }
        };
        List<PlusCalculator> plusCalculatorList=List.of(calculator);
        assertSimpleTest(() ->
                assertThatExceptionOfType(BlankSeparatorException.class)
                        .isThrownBy(() -> calculatorService.validateBlankSpeparatorList(plusCalculatorList)
                        ));

    }
}
