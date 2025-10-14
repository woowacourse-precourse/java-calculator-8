package calculator.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class InputValidatorTest {

    private final InputValidator inputValidator = new InputValidator();

    @ParameterizedTest
    @ValueSource(strings ={
            "//;\\n1",
            "2:3:4:5",
            "2:3,4:5",
            "2,3,4,5",
            "//(\\n2",
            "//%*^\\n1"
    })
    void 유효한_요청이면_예외가_발생하지_않는다(String input) {
        // when & then
        assertDoesNotThrow(()-> inputValidator.validateInput(input));
    }

    @ParameterizedTest
    @NullSource
    @EmptySource
    @ValueSource(strings = {" ", "  ","\t","\n"})
    void 입력값을_비워두면_예외가_발생한다(String input){
        // when & then
        assertThatThrownBy(()-> inputValidator.validateInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("잘못된 입력 형식입니다. 커스텀 구분자는 //...\\n 형태여야 하며, 숫자 구간에는 숫자와 , : 만 허용됩니다.");
    }

    @ParameterizedTest
    @ValueSource(strings ={
            "2%3%4%5",
            "2^3^4^5",
            "2^3%4&5",
    })
    void 콜론_이외의_구분자를_사용하면_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(()-> inputValidator.validateInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("잘못된 입력 형식입니다. 커스텀 구분자는 //...\\n 형태여야 하며, 숫자 구간에는 숫자와 , : 만 허용됩니다.");
    }

    @ParameterizedTest
    @ValueSource(strings ={
            "/;\\n1",
            "//;\n1",
            ";\\n1",
            "//;\\1"
    })
    void 적절하지_못한_방법으로_커스텀_구분자를_요청하면_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(()-> inputValidator.validateInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("잘못된 입력 형식입니다. 커스텀 구분자는 //...\\n 형태여야 하며, 숫자 구간에는 숫자와 , : 만 허용됩니다.");
    }
}
