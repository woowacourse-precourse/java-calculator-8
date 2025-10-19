package calculator.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

class CalculatorTest {

    private static Operands createOperands(String operands) {
        return new Operands(operands);
    }

    private static Calculator createCalculator(Operands operands) {
        return new Calculator(operands);
    }

    @DisplayName("생성자에 유효한 입력값(Operands 객체)을 입력하면 Calculator 인스턴스가 생성된다.")
    @Test
    void givenOperandsObject_whenCreateCalculator_thenSuccess() {
        //Given
        final Operands operands = createOperands("1,2:3");

        //When & Then
        assertThatCode(() -> createCalculator(operands))
            .doesNotThrowAnyException();
    }

    @DisplayName("Operands 객체에 저장되어 있는 숫자들의 합을 객체에 저장한다.")
    @Test
    void whenCreateCalculator_thenSaveOperandsSumResult() {
        //Given
        final Operands operands = createOperands("1,2:3");

        //When
        final Calculator calculator = createCalculator(operands);

        //Then
        assertThat(calculator.getResult()).isEqualTo(6);
    }
}
