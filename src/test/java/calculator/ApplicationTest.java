package calculator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ApplicationTest extends NsTest {

    @Nested
    @DisplayName("정상 동작 시나리오")
    class HappyPathScenarios {

        @Test
        @DisplayName("기본 구분자만 포함된 문자열이 들어올 때, 합계가 출력된다.")
        void 기본구분자_포함_문자열() {
            assertSimpleTest(() -> {
                run("1,2:3");
                assertThat(output()).contains("결과 : 6");
            });
        }

        @Test
        @DisplayName("커스텀 구분자만 포함된 문자열이 들어올 때, 합계가 출력된다.")
        void 커스텀구분자_포함_문자열() {
            assertSimpleTest(() -> {
                run("//;\\n1;2;3");
                assertThat(output()).contains("결과 : 6");
            });
        }

        @Test
        @DisplayName("빈 문자열이 들어올 때, 0을 출력된다.")
        void 빈_문자열() {
            assertSimpleTest(() -> {
                // 스트림에 개행 넣어서 빈 문자열 유도
                run("\n");
                assertThat(output()).contains("결과 : 0");
            });
        }

    }

    @Nested
    @DisplayName("예외 및 엣지 케이스 시나리오")
    class EdgeCassScenarios {

        @Test
        @DisplayName("음수가 포함된 문자열이 들어올 때, IllegalArgumentException이 발생한다.")
        void 음수_포함_문자열() {
            assertSimpleTest(() ->
                    assertThatThrownBy(() -> runException("1,2:-3"))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        @DisplayName("구분자 규칙에 벗어난 문자가 포함된 문자열이 들어올 때, IllegalArgumentException이 발생한다.")
        void 구분자규칙_벗어난_문자_포함_문자열() {
            assertSimpleTest(() ->
                    assertThatThrownBy(() -> runException("1k2:3"))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        @DisplayName("양의 실수가 포함된 문자열이 들어올 때, IllegalArgumentException이 발생한다.")
        void 양의_실수_포함_문자열() {
            assertSimpleTest(() ->
                    assertThatThrownBy(() -> runException("1.3,2:3"))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
