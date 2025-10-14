package calculator;

import calculator.exception.CustomException;
import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {

    @Test
    void 커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "'1,2,3', 6",
            "'1:2:3', 6",
            "'1,2:3', 6"
    })
    void 기존_구분자를_사용하는_경우_결과를_반환한다(String input, int expected) {
        assertSimpleTest(() -> {
            run(input);
            assertThat(output()).contains("결과 : " + expected);
        });
    }

    @ParameterizedTest
    @CsvSource({
            "'//;\\n1;2;3', 6",
            "'//;\\n1,2,3', 6",
            "'//;\\n1,2;3', 6",
            "'//;\\n1:2;3', 6",
    })
    void 커스텀_구분자를_등록하는_경우_결과를_반환한다(String input, int expected) {
        assertSimpleTest(() -> {
            run(input);
            assertThat(output()).contains("결과 : " + expected);
        });
    }

    @ParameterizedTest
    @ValueSource(strings ={
            "//;\\n1&2&3",
            "//;\\n1^2^3",
            "//;\\n1^2&3"
    })
    void 커스텀_구분자와_허용된_구분자_이외의_구분자를_사용하면_예외가_발생한다(String input) {
        assertSimpleTest(() -> {
            assertThatThrownBy(()-> run(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(CustomException.INVALID_INPUT.getMessage());
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
