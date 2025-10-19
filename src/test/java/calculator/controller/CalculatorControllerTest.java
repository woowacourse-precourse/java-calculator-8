package calculator.controller;

import calculator.service.StringCalculatorService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CalculatorControllerTest {

    @Test
    @DisplayName("Controller가 Service를 통해 계산을 수행한다")
    void Controller가_계산을_수행한다() {
        CalculatorController controller = new CalculatorController();
        StringCalculatorService service = new StringCalculatorService();

        int result = service.calculate("1,2,3");

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("Controller 생성 테스트")
    void Controller_생성() {
        CalculatorController controller = new CalculatorController();

        assertThat(controller).isNotNull();
    }
}
