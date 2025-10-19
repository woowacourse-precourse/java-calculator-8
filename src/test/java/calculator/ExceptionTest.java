package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.Test;

public class ExceptionTest extends NsTest {
    @Test
    void 빈_문자열_예외_테스트() {
        // given
        Parser parser = new Parser();
        String input = "";

        // when
        List<String> result = parser.splitTokens(input);

        // then
        List<String> expected = List.of();
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 입력_0_포함_예외_테스트() {
        // given
        Parser parser = new Parser();
        String input = "1,2,0";

        // when
        // then
        assertThatThrownBy(() -> parser.splitTokens(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력_음수_포함_예외_테스트() {
        // given
        Parser parser = new Parser();
        String input = "1,2,-2";

        // when
        // then
        assertThatThrownBy(() -> parser.splitTokens(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력_문자_포함_예외_테스트() {
        // given
        Parser parser = new Parser();
        String input = "1,b,c";

        // when
        // then
        assertThatThrownBy(() -> parser.splitTokens(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력에_특수문자_예외_테스트() {
        // given
        Parser parser = new Parser();
        String input = "1,!,3";

        // when
        // then
        assertThatThrownBy(() -> parser.splitTokens(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력에_오버플로우_예외_테스트() {
        // given
        Parser parser = new Parser();
        String input = "99999999999,2,3";

        // when
        // then
        assertThatThrownBy(() -> parser.splitTokens(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 등록되지_않은_구분자_예외_테스트() {
        // given
        Parser parser = new Parser();
        String input = "1;2;3";

        // when
        // then
        assertThatThrownBy(() -> parser.splitTokens(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 커스텀_구분자_양식_예외_테스트() {
        // given
        Parser parser = new Parser();
        String input = "//;1;2;3";

        // when
        // then
        assertThatThrownBy(() -> parser.splitTokens(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력_띄어쓰기_예외_테스트() {
        // given
        Parser parser = new Parser();
        String input = "1,2 ,3";

        // when
        // then
        assertThatThrownBy(() -> parser.splitTokens(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력_구분자_위치_예외_테스트() {
        // given
        Parser parser = new Parser();
        String input = "1,2,";

        // when
        // then
        assertThatThrownBy(() -> parser.splitTokens(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
