package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    // 기본 제공 케이스 유지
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

    // 예외 케이스 - 공백 정책
    @Test
    @DisplayName("선행/후행 공백 금지")
    void reject_leading_trailing_whitespace() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(" 1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2 "))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//***\\n1*** 2***3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("공백만 입력 금지")
    void reject_only_whitespace() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(" \t"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("구분자 양옆 공백 불허")
    void reject_spaces_around_delimiter() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1 , 2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1 : 2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("공백은 기본 구분자가 아님")
    void whitespace_is_not_default_delimiter() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("12 3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("커스텀: 헤더 1칸 vs 본문 2칸(불일치)")
    void custom_space_mismatch() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("// \\n1  2")) // 헤더: 1칸, 본문: 2칸
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // 예외 케이스 - 구분자/토큰 형식
    @Test
    @DisplayName("헤더만 있고 numbers 없음")
    void header_only_no_numbers() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//***\\n"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("시작/끝/연속 구분자 → 빈 토큰 예외")
    void delimiter_position_creates_empty_tokens() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1::2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("숫자 아님(문자 포함)")
    void non_numeric_token() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,/,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,a"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("0 또는 음수 포함 금지")
    void zero_or_negative_rejected() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("0,1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("00,1")) // 값이 0
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
