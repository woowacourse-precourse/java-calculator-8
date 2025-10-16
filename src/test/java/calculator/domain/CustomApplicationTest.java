package calculator.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.Application;
import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CustomApplicationTest extends NsTest {
    @Test
    @DisplayName("비어있는 값이 들어오면, 0이 나와야한다")
    void test1() {
        assertSimpleTest(() -> {
            run("\n");
            assertThat(output()).contains("결과 : %d".formatted(0));
        });
    }
    @ParameterizedTest
    @CsvSource(value = {
            "1,2+3",
            "1,2,3+6",
            "1,2:3+6",
            "//;\\n1;2;3+6",
            "1+1"
    },delimiter = '+')
    @DisplayName("나머지 요구사항 예시는 통과해야함")
    void test2(String readLine,int expect) {
        assertSimpleTest(() -> {
            run(readLine);
            assertThat(output()).contains("결과 : %d".formatted(expect));
        });
    }
    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}

