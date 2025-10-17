package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    @DisplayName("계산기 객체를 성공적으로 생성할 수 있다.")
    void should_create_calculator() {
        Calculator calculator = new Calculator();
    }

}