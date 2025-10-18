package calculator.service;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ParserTest {
    Parser parser = new Parser();

    @Test
    void 기본_파싱_테스트() {
        assertSimpleTest(() -> {
            List<Long> result = parser.getParsedNumbers(Arrays.asList("1", "2", "3"));
            assertThat(result).containsExactly(1L, 2L, 3L);
        });
    }

    @Test
    void 양의_정수_이외의_값이_포함된_경우_오류_발생_테스트1() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                parser.getParsedNumbers(Arrays.asList("-1", "2", "3"));
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 양의_정수_이외의_값이_포함된_경우_오류_발생_테스트2() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                parser.getParsedNumbers(Arrays.asList("0", "2", "3"));
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 양의_정수_이외의_값이_포함된_경우_오류_발생_테스트3() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                parser.getParsedNumbers(Arrays.asList("", "2", "3"));
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 양의_정수_이외의_값이_포함된_경우_오류_발생_테스트4() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                parser.getParsedNumbers(Arrays.asList("1.1", "2", "3"));
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 양의_정수_이외의_값이_포함된_경우_오류_발생_테스트5() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                parser.getParsedNumbers(Arrays.asList("a", "2", "3"));
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }
}