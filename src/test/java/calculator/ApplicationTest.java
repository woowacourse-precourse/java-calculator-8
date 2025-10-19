package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    // ===== 기본 구분자 올바른 입력 테스트 =====
    @Test
    void 기본_구분자_사용() {
        assertSimpleTest(() -> {
            run("1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 빈_입력() {
        assertSimpleTest(() -> {
            run("\n");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 기본_구분자만_입력() {
        assertSimpleTest(() -> {
            run(",:,,::");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 기본_구분자_복합_사용() {
        assertSimpleTest(() -> {
            run(":3,7:,5:");
            assertThat(output()).contains("결과 : 15");
        });
    }

    // ===== 커스텀 구분자 올바른 입력 테스트 =====
    @Test
    void 커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자_빈_입력() {
        assertSimpleTest(() -> {
            run("//;\\n");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 커스텀_구분자_공백_사용() {
        assertSimpleTest(() -> {
            run("// \\n 1   3");
            assertThat(output()).contains("결과 : 4");
        });
    }

    @Test
    void 커스텀_숫자_사용() {
        assertSimpleTest(() -> {
            run("//5\\n152535");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자_복합_사용() {
        assertSimpleTest(() -> {
            run("//!\\n!1,!2:3,");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 정규식_기호를_커스텀_구분자로_사용() {
        assertSimpleTest(() -> {
            run("//.\\n1.2.3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    // ===== 기본 구분자 틀린 입력 테스트 =====
    @Test
    void 음수_입력_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("-1,2,3"))
            .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 공백_입력_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException(" "))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자_0_입력_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("0"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 선행_0_입력_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("1,02,3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void int_범위_초과_입력_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("9999999999,1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void int_범위_초과_합계_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("2147483647,1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // ===== 커스텀 구분자 틀린 입력 테스트 =====
    @Test
    void 기본_구분자를_커스텀_구분자로_사용() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("//,\\n1,2:3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
