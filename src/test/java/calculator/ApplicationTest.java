package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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

    // 정상 케이스
    @Test
    @DisplayName("빈 문자열이면 0 반환")
    void empty_input_returns_zero() {
        assertSimpleTest(() -> {
            run("\n");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    @DisplayName("기본 구분자(, :) 합산")
    void default_delimiters_sum() {
        assertSimpleTest(() -> {
            run("1,2");
            assertThat(output()).contains("결과 : 3");
        });
        assertSimpleTest(() -> {
            run("1,2,3");
            assertThat(output()).contains("결과 : 6");
        });
        assertSimpleTest(() -> {
            run("1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    @DisplayName("커스텀 구분자 - 세미콜론")
    void custom_delimiter_semicolon() {
        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    @DisplayName("커스텀 구분자 - 메타문자(*) 및 점(.)")
    void custom_delimiter_metachar() {
        assertSimpleTest(() -> {
            run("//*\\n1*2*3");
            assertThat(output()).contains("결과 : 6");
        });
        assertSimpleTest(() -> {
            run("//.\\n1.2");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    @DisplayName("커스텀 구분자 - 기본 구분자(,)와 동일해도 정상")
    void custom_same_as_default() {
        assertSimpleTest(() -> {
            run("//,\\n1,2");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    @DisplayName("커스텀 구분자 - 공백 1칸 / 탭")
    void custom_delimiter_whitespace_and_tab() {
        assertSimpleTest(() -> {
            run("// \\n12 3"); // 스페이스 1칸
            assertThat(output()).contains("결과 : 15");
        });
        assertSimpleTest(() -> {
            run("//\\t\\n1\t2\t3"); // 탭(리터럴 \t 사용), 실행 입력에는 실제 탭이 포함됨
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    @DisplayName("leading zero 허용: 001, 002 → 3")
    void leading_zero_allowed() {
        assertSimpleTest(() -> {
            run("//,\\n01,002");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    @DisplayName("커스텀 헤더의 리터럴 \\n 과 실제 개행 모두 지원 - 단일 라인 리터럴 테스트")
    void custom_literal_newline_supported() {
        assertSimpleTest(() -> {
            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
