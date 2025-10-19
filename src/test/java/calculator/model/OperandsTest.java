package calculator.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OperandsTest {

    private static Operands createOperands(String operands) {
        return new Operands(operands);
    }

    @DisplayName("생성자에 유효한 입력값(기본 구분자를 포함한 문자열)을 입력하면 Operands 인스턴스가 생성된다.")
    @Test
    void givenOperandsContainsDefaultSeparatorWhenCreateOperandsThenSuccess() {
        //Given
        final String operands = "1,2:3";

        //When & Then
        assertThatCode(() -> createOperands(operands))
            .doesNotThrowAnyException();
    }

    @DisplayName("생성자에 유효한 입력값(커스텀 구분자를 포함한 문자열)을 입력하면 Operands 인스턴스가 생성된다.")
    @Test
    void givenOperandsContainsCustomSeparatorWhenCreateOperandsThenSuccess() {
        //Given
        final String operands = "//;\\n1;2;3";

        //When & Then
        assertThatCode(() -> createOperands(operands))
            .doesNotThrowAnyException();
    }

    @DisplayName("문자열로 null이 들어오면 예외가 발생한다.")
    @Test
    void thrownExceptionWhenOperandsIsNull() {
        //Given
        final String operands = null;

        //When & Then
        assertThatThrownBy(() -> createOperands(operands))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("문자열은 한 글자 이상 작성해야 해요.");
    }

    @DisplayName("문자열로 공백이 들어오면 예외가 발생한다.")
    @Test
    void thrownExceptionWhenOperandsIsEmpty() {
        //Given
        final String operands = "";

        //When & Then
        assertThatThrownBy(() -> createOperands(operands))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("문자열은 한 글자 이상 작성해야 해요.");
    }

    @DisplayName("문자열에 정해진 구분자(,:커스텀구분자)가 아닌 다른 값이 들어오면 예외가 발생한다.")
    @Test
    void thrownExceptionWhenOperandsContainsOtherCharacters() {
        //Given
        final String operands = "1.2.3";

        //When & Then
        assertThatThrownBy(() -> createOperands(operands))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("올바르지 않은 형태의 문자열이에요.");
    }

    @DisplayName("문자열의 구분자를 기준으로 피연산자들을 리스트로 객체에 저장한다.")
    @Test
    void whenCreateOperands_thenSaveOperandList() {
        //Given
        final String operands = "1,2:3";

        //When
        final Operands operandNumbers = createOperands(operands);

        //Then
        assertThat(operandNumbers.getOperands()).hasSize(3);
    }
}
