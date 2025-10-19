package calculator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertThrows;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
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
    void 예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("쉼표 구분자를 가지는 문자열을 숫자의 합으로 반환")
    void inputHasComma() {
        assertSimpleTest(() -> {
            run("1,2");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    @DisplayName("콜론 구분자를 가지는 문자열을 숫자의 합으로 반환")
    void inputHasColon() {
        assertSimpleTest(() -> {
            run("1:2");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    @DisplayName("쉼표, 콜론 구분자를 동시에 가지는 문자열을 숫자의 합으로 반환")
    void inputHasCommaAndColon() {
        assertSimpleTest(() -> {
            run("1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    @DisplayName("커스텀 구분자를 가지는 문자열을 숫자의 합으로 반환")
    void inputHasCustomDelimiter() {
        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    @DisplayName("커스텀 구분자를 가지는 문자열을 숫자의 합으로 반환")
    void inputHasCustomDelimiterAndDefault() {
        assertSimpleTest(() -> {
            run("//;\\n1;2:3,4");
            assertThat(output()).contains("결과 : 10");
        });
    }

    @Test
    @DisplayName("파싱된 문자열이 빈 문자열일 경우 0 반환")
    void parsedStringIsEmpty() {
        assertSimpleTest(() -> {
            run(",");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    @DisplayName("구분자 이외의 문자가 문자열에 존재하는 경우 예외 반환")
    void inputContainsNonDelimiter() {
        assertSimpleTest(() -> {
            Exception exception = assertThrows(IllegalArgumentException.class, () -> run("1:2#3"));
            assertThat(exception.getMessage()).contains("문자열에 설정하지 않은 구분자 문자가 존재합니다.");
        });
    }

    @Test
    @DisplayName("더하기에 사용될 숫자가 범위를 초과할 경우 예외 반환")
    void inputContainsLargeNumber() {
        assertSimpleTest(() -> {
            Exception exception = assertThrows(IllegalArgumentException.class, () -> run("1000000000:2"));
            assertThat(exception.getMessage()).contains("더하기에 사용될 숫자는 9자리 이내로 입력해주세요.");
        });
    }

    @Test
    @DisplayName("더하기 결과가 범위를 초과할 경우 예외 반환")
    void resultIsLargeNumber() {
        assertSimpleTest(() -> {
            Exception exception = assertThrows(IllegalArgumentException.class,
                    () -> run("999999999:999999999,999999999,999999999,999999999"));
            assertThat(exception.getMessage()).contains("더하기 결과가 범위를 초과했습니다.");
        });
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
