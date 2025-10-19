package calculator.service;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SpliterTest {
    Spliter spliter = new Spliter();

    @Test
    void 기본_구분자_작동_테스트1() {
        assertSimpleTest(() -> {
            List<String> result = spliter.splitUserInput("1:2:3");
            assertThat(result).containsExactly("1", "2", "3");
        });
    }

    @Test
    void 기본_구분자_작동_테스트2() {
        assertSimpleTest(() -> {
            List<String> result = spliter.splitUserInput("1,2,3");
            assertThat(result).containsExactly("1", "2", "3");
        });
    }

    @Test
    void 기본_구분자_작동_테스트3() {
        assertSimpleTest(() -> {
            List<String> result = spliter.splitUserInput("1:2,3");
            assertThat(result).containsExactly("1", "2", "3");
        });
    }

    @Test
    void 커스텀_구분자_작동_테스트1() {
        assertSimpleTest(() -> {
            List<String> result = spliter.splitUserInput("//;\\n1;2;3");
            assertThat(result).containsExactly("1", "2", "3");
        });
    }

    @Test
    void 커스텀_구분자_작동_테스트2() {
        assertSimpleTest(() -> {
            List<String> result = spliter.splitUserInput("//?\\n1?2?3");
            assertThat(result).containsExactly("1", "2", "3");
        });
    }

    @Test
    void 커스텀_구분자_작동_테스트3() {
        assertSimpleTest(() -> {
            List<String> result = spliter.splitUserInput("//!\\n1!2:3");
            assertThat(result).containsExactly("1", "2", "3");
        });
    }

    @Test
    void 커스텀_구분자_작동_테스트4() {
        assertSimpleTest(() -> {
            List<String> result = spliter.splitUserInput("//!!\\n1!!2:3");
            assertThat(result).containsExactly("1", "2", "3");
        });
    }

    @Test
    void 공백_입력_테스트() {
        assertSimpleTest(() -> {
            List<String> result = spliter.splitUserInput("");
            assertThat(result).isEmpty();
        });
    }

    @Test
    void 공백_입력_테스트2() {
        assertSimpleTest(() -> {
            List<String> result = spliter.splitUserInput(" ");
            assertThat(result).containsExactly(" ");
        });
    }

    @Test
    void 커스텀_구분자_입력양식_오류검증_테스트1() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                spliter.splitUserInput("//;1:2:3");
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 커스텀_구분자_입력양식_오류검증_테스트2() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                spliter.splitUserInput("//!\n1:2:3");
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 커스텀_구분자_입력양식_오류검증_테스트3() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                spliter.splitUserInput("//!\\\n1:2:3");
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 커스텀_구분자에_아무것도_입력하지_않은_경우_오류_발생_테스트() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                spliter.splitUserInput("//\\n123");
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 커스텀_구분자에_공백을_입력한_경우_오류_발생_테스트() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                spliter.splitUserInput("// \\n1 2 3");
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 커스텀_구분자에_숫자를_입력한_경우_오류_발생_테스트() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                spliter.splitUserInput("//1\\n1:2:3");
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }
}