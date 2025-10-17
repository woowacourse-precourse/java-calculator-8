package calculator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

class ApplicationTest extends NsTest {

    @Test
    void 커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Test
    void 빈문자열이면_0을_반환() {
        assertSimpleTest(() ->
                assertThat(Application.calculate("")).isZero()
        );
    }

    @Test
    void 기본구분자_쉼표_콜론으로_합산() {
        assertSimpleTest(() ->
                assertThat(Application.calculate("1,2:3")).isEqualTo(6)
        );
    }

    @Test
    void 커스텀구분자를_한개등록해_합산() {
        assertSimpleTest(() ->
                assertThat(Application.calculate("//;\\n1;2;3")).isEqualTo(6)
        );
    }

    @Test
    void 커스텀구분자를_여러번등록해_합산() {
        assertSimpleTest(() ->
                assertThat(Application.calculate("//**\\n//&&\\n1**2&&3")).isEqualTo(6)
        );
    }

    @Test
    void 공백을_구분자로등록해_합산() {
        assertSimpleTest(() ->
                assertThat(Application.calculate("// \\n1 2 3")).isEqualTo(6)
        );
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 개행문자_없으면_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> Application.calculate("//;1;2;3"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("\\n 이 없습니다")
        );
    }

    @Test
    void 구분자_비어있으면_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> Application.calculate("//\\n1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("구분자가 비어 있습니다.")
        );
    }

    @Test
    void 숫자_구분자_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> Application.calculate("//1\\n1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("숫자는 구분자로 사용할 수 없습니다")
        );
    }

    @Test
    void 선행구분자_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> Application.calculate(",1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("연속/선행 구분자는 허용되지 않습니다.")
        );
    }

    @Test
    void 연속구분자_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> Application.calculate("1,,2"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("연속/선행 구분자는 허용되지 않습니다.")
        );
    }

    @Test
    void 후행구분자_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> Application.calculate("1,2,"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("후행 구분자는 허용되지 않습니다.")
        );
    }

    @Test
    void 음수_포함_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> Application.calculate("1,-2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("음수는 허용되지 않습니다")
        );
    }

    @Test
    void 숫자사이_공백_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> Application.calculate("1, 2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("공백은 허용되지 않습니다.")
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
