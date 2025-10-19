package calculator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class CustomApplicationTest extends NsTest {

    @ParameterizedTest
    @CsvSource(value = {
            "1=1",
            "1,2,3=6",
            "1:2:3=6",
            "10,200:3000=3210",
            "01,001,0001,00001=4"
    }, delimiter = '=')
    @DisplayName("기본 구분자 사용")
    void defaultDelimiter(String input, int expected) {
        assertSimpleTest(() -> {
            run(input);
            assertThat(output()).contains("결과 : " + expected);
        });
    }

    @ParameterizedTest
    @CsvSource(value = {
            "//;\\n1=1",
            "//;\\n1;2;3=6",
            "//;\\n01;001;0001=3",
            "//더\\n10더200더3000=3210"
    }, delimiter = '=')
    @DisplayName("커스텀 구분자 사용")
    void customDelimiter(String input, int expected) {
        assertSimpleTest(() -> {
            run(input);
            assertThat(output()).contains("결과 : " + expected);
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {
            " ",
            ",,",
            "1,2,",
            "!,2,3",
            "0,2,3",
            "-1,2,3",
            "1;2;3",
            "/;\\n1;2;3",
            "//\\n1;2;3",
            "//;\\n1,2,3",
            "//;;\\n1;;2;;3"
    })
    @DisplayName("예외 테스트")
    void exception(String input) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> {
                    try {
                        runException(input);
                    } catch (NoSuchElementException e) {
                        System.out.print("에러: ");
                        System.out.println(e.getClass().getSimpleName());
                    }
                })
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    protected void runMain() {
        Application.main(new String[]{});
    }
}
