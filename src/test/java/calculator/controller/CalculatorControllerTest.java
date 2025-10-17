package calculator.controller;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.input.ConsoleInput;
import calculator.output.ConsoleOutput;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CalculatorControllerTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "",             // 입력값이 공백이거나 없는 경우
            "1;2;3",        // 커스텀 구분자 지정 없이, 기본 구분자 외의 구분자를 사용한 경우
            "//;\\n1+2+3",  // 커스텀 구분자 외의 구분자를 사용한 경우
            "/;\\n1;2;3",   // 잘못된 커스텀 구분자 지정 양식을 사용한 경우
            "//\\n1;2;3",   // 커스텀 구분자가 없는 경우
            "!,2,3",        // 피연산자가 숫자가 아닌 문자인 경우
            "-1,2,3"        // 피연산자가 양수가 아닌 경우
    })
    @DisplayName("입력값 예외 테스트")
    void exceptionsTest(String input) throws NoSuchMethodException, IllegalAccessException {
        // given
        CalculatorController calculatorController = new CalculatorController(new ConsoleInput(), new ConsoleOutput());
        Method method = calculatorController.getClass().getDeclaredMethod("calculate", String.class);
        method.setAccessible(true);

        // when
        try {
            method.invoke(calculatorController, input);
        } catch (InvocationTargetException e) {

            // then
            assertThat(e.getTargetException()).isExactlyInstanceOf(IllegalArgumentException.class);
        }
    }
}