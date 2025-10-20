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
            // 커스텀 구분자를 선언만 했을 경우
            run("//;\\n");
            assertThat(output()).contains("결과 : 0");

            // 커스텀 구분자 선언 후 구분자만 입력했을 경우
            run("//;\\n,:;");
            assertThat(output()).contains("결과 : 0");

            // 커스텀 구분자 선언 후 숫자(한 자릿수)만 입력했을 경우
            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");

            // 커스텀 구분자 선언 후 커스텀 구분자를 입력했을 경우
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");

            // 커스텀 구분자 선언 후 기본 구분자, 커스텀 구분자를 입력했을 경우
            run("//;\\n100,20;;30");
            assertThat(output()).contains("결과 : 150");

            // 커스텀 구분자 선언 후  기본 구분자, 커스텀 구분자를 입력했을 경우
            run("//^\\n100,20^^30");
            assertThat(output()).contains("결과 : 150");

            // 커스텀 구분자(정규식의 메타 문자) 선언 후  기본 구분자, 커스텀 구분자를 입력했을 경우
            run("//\\\\n100,20\\\\30");
            assertThat(output()).contains("결과 : 150");

            // 커스텀 구분자(정규식의 메타 문자) 선언 후  기본 구분자, 커스텀 구분자를 입력했을 경우
            run("//?\\n100,20??30");
            assertThat(output()).contains("결과 : 150");

            // 커스텀 구분자(정규식의 메타 문자) 선언 후  기본 구분자, 커스텀 구분자를 입력했을 경우
            run("//.\\n100,20..30");
            assertThat(output()).contains("결과 : 150");

            // 커스텀 구분자(이스케이프 시퀀스 \") 선언 후  기본 구분자, 커스텀 구분자를 입력했을 경우
            run("//\"\\n100,20\"\"30");
            assertThat(output()).contains("결과 : 150");

            // 커스텀 구분자(이스케이프 시퀀스 \t) 선언 후  기본 구분자, 커스텀 구분자를 입력했을 경우
            run("// \\n100,20       30");
            assertThat(output()).contains("결과 : 150");

            // 커스텀 구분자(이스케이프 시퀀스 \b) 선언 후  기본 구분자, 커스텀 구분자를 입력했을 경우
            run("//\b\\n100:20\b\b30");
            assertThat(output()).contains("결과 : 150");

            // 커스텀 구분자(이스케이프 시퀀스 \f) 선언 후  기본 구분자, 커스텀 구분자를 입력했을 경우
            run("//\f\\n100:20\f\f30");
            assertThat(output()).contains("결과 : 150");

            // 커스텀 구분자(이스케이프 시퀀스 \111) 선언 후  기본 구분자, 커스텀 구분자를 입력했을 경우
            run("//\111\\n100,20\111\11130");
            assertThat(output()).contains("결과 : 150");


        });
    }

    @Test
    void 커스텀_구분자_미사용() {
        assertSimpleTest(() -> {
            // 입력값이 empty일 경우
            run("\n");
            assertThat(output()).contains("결과 : 0");

            // 구분자만 입력했을 경우
            run(",,,");
            assertThat(output()).contains("결과 : 0");

            // 숫자(한 자릿수)만 입력했을 경우
            run("1");
            assertThat(output()).contains("결과 : 1");

            // 숫자(한 자릿수)와 구분자를 입력했을 경우
            run("1,2,3");
            assertThat(output()).contains("결과 : 6");

            // 숫자(두 자릿수 이상)와 구분자를 입력했을 경우
            run("100,20,,30");
            assertThat(output()).contains("결과 : 150");

            // 계산 결과가 int의 최댓값보다 큰 숫자와 구분자를 입력했을 경우
            run("99999999999999,1");
            assertThat(output()).contains("결과 : 100000000000000");

            // 문자열을 숫자로 변환했을 때, 양수인 문자열과 구분자를 입력했을 경우
            run("0000000001,1");
            assertThat(output()).contains("결과 : 2");
        });
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() -> {
            // 음수를 입력했을 경우
            assertThatThrownBy(() -> runException("-1,2,3"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 구분자가 아닌 문자를 입력했을 경우
            assertThatThrownBy(() -> runException("1@2"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 구분자가 아닌 문자(소수)를 입력했을 경우
            assertThatThrownBy(() -> runException("1.2"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 0을 입력했을 경우
            assertThatThrownBy(() -> runException("0,1,2"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 0을 입력했을 경우
            assertThatThrownBy(() -> runException("000,1,2"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 선언한 커스텀 구분자가 기본 구분자일 경우
            assertThatThrownBy(() -> runException("//,\\n10,20,30"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 선언한 커스텀 구분자가 숫자일 경우
            assertThatThrownBy(() -> runException("//0\\n102030"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 선언한 커스텀 구분자가 '-'일 경우
            assertThatThrownBy(() -> runException("//-\\n1-2-3"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 선언한 커스텀 구분자가 '\r'일 경우
            assertThatThrownBy(() -> runException("//\r\\n100,20\r\r30"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 선언한 커스텀 구분자가 '\n'일 경우
            assertThatThrownBy(() -> runException("//\n\\n100,20\n\n30"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 선언한 커스텀 구분자가 리터럴 문자열(\\n)일 경우
            assertThatThrownBy(() -> runException("//\\n\\n100,20\\n\\n30"))
                    .isInstanceOf(IllegalArgumentException.class);

            // 선언한 커스텀 구분자가 리터럴 문자열(\\t)일 경우
            assertThatThrownBy(() -> runException("//\\t\\n100,20\\t\\t30"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
