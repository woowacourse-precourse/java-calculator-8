package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class ApplicationAllCasesTest extends NsTest {

    // 정상 케이스

    @Test
    @DisplayName("빈 입력 → 0 처리")
    void emptyInput_returns() {
        //given
        final String input = "\n";
        assertSimpleTest(() -> {
            //when
            run(input);
            //then
            assertThat(output()).contains("결과 : 0");
        });
    }


    @Test
    @DisplayName("기본 구분자 혼용(, :)")
    void mixedDefaultDelims_returns() {
        //given
        final String input = "1,2:3,4:5";
        assertSimpleTest(() -> {
            //when
            run(input);
            //then
            assertThat(output()).contains("결과 : 15");
        });
    }

    @Test
    @DisplayName("커스텀 구분자 1글자 사용(리터럴 \\n)")
    void customDelim_single_returns() {
        //given
        final String input = "//;\\n1;2;3;4;5";
        assertSimpleTest(() -> {
            //when
            run(input);
            //then
            assertThat(output()).contains("결과 : 15");
        });
    }

    @Test
    @DisplayName("커스텀 구분자 + 기본 구분자 혼용")
    void customAndDefaultMixed_returns() {
        //given
        final String input = "//;\\n1;2,3:4,5";
        assertSimpleTest(() -> {
            //when
            run(input);
            //then
            assertThat(output()).contains("결과 : 15");
        });
    }

    // 예외 케이스

    @Test
    @DisplayName("음수 포함 시 예외")
    void containsNegative_throws() {
        //given
        final String input = "-1,2,3,-4,5";
        assertSimpleTest(() -> {
            // when & then
            assertThatThrownBy(() -> runException(input))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    @DisplayName("정수가 아닌 토큰 포함 시 예외")
    void containsNonDigit_throws() {
        //given
        final String input = "1,a,3,b";
        assertSimpleTest(() -> {
            // when & then
            assertThatThrownBy(() -> runException(input))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    @DisplayName("연속 구분자(빈 토큰) 예외")
    void consecutiveDelims_throws() {
        //given
        final String input = "1,,2";
        assertSimpleTest(() -> {
            // when & then
            assertThatThrownBy(() -> runException(input))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    @DisplayName("구분자로 끝나면 예외")
    void endsWithDelim_throws() {
        //given
        final String input = "1,2,";
        assertSimpleTest(() -> {
            // when & then
            assertThatThrownBy(() -> runException(input))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    @DisplayName("공백 토큰 포함 시 예외")
    void containsBlankToken_throws() {
        //given
        final String input = "1, ,3";
        assertSimpleTest(() -> {
            // when & then
            assertThatThrownBy(() -> runException(input))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    @DisplayName("'//'로 시작하지만 개행(\\n) 표기가 없으면 예외")
    void customHeader_noNewline_throws() {
        //given
        final String input = "//;1;2;3";
        assertSimpleTest(() -> {
            // when & then
            assertThatThrownBy(() -> runException(input))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    @DisplayName("커스텀 구분자가 1글자가 아니면 예외")
    void customDelim_notSingleChar_throws() {
        //given
        final String input = "//**\\n1**2";
        assertSimpleTest(() -> {
            // when & then
            assertThatThrownBy(() -> runException(input))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    @DisplayName("커스텀 구분자가 숫자면 예외")
    void customDelim_isDigit_throws() {
        //given
        final String input = "//1\\n1,2";
        assertSimpleTest(() -> {
            // when & then
            assertThatThrownBy(() -> runException(input))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    @DisplayName("커스텀 선언 뒤 본문이 비어있으면 예외")
    void customHeader_emptyBody_throws() {
        //given
        final String input = "//;\\n";
        assertSimpleTest(() -> {
            // when & then
            assertThatThrownBy(() -> runException(input))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    @DisplayName("공백만 입력 시 예외(빈 문자열과 다름)")
    void spacesOnly_throws() {
        //given
        final String input = "   ";
        assertSimpleTest(() -> {
            // when & then
            assertThatThrownBy(() -> runException(input))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
