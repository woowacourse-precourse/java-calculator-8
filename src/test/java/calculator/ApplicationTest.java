package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("ApplicationTest")
class ApplicationTest extends NsTest {

    // 1. 기본 요구사항 테스트

    @Test
    @DisplayName("1. 빈 문자열 입력 시 결과 0을 출력한다.")
    void 빈_문자열_입력_시_결과_0_출력() {
        assertSimpleTest(() -> {
            run("\n");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    @DisplayName("2. 쉼표(,) 또는 콜론(:) 기본 구분자 혼용 시 합계를 출력한다.")
    void 기본_구분자_사용_시_합계_출력() {
        assertSimpleTest(() -> {
            run("10,5:2,1:1");
            assertThat(output()).contains("결과 : 19");
        });
    }

    @Test
    @DisplayName("3. 커스텀 구분자(//;\\n) 사용 시 여러 숫자의 합(6)을 출력한다.")
    void 커스텀_구분자_사용_여러_숫자_합() {
        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    // 2. 예외 처리 요구사항 테스트

    @Test
    @DisplayName("4. 음수 입력 시 IllegalArgumentException이 발생한다.")
    void 음수_입력_시_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("6. 숫자 외 문자(a) 입력 시 IllegalArgumentException이 발생한다.")
    void 숫자_외_문자_입력_시_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,a,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("7. 구분자 중복 입력(1,,2:3) 시 IllegalArgumentException이 발생한다.")
    void 구분자_중복_입력_시_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,,2:3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("12. 음수 여러 개(-1,-2) 입력 시 IllegalArgumentException이 발생한다.")
    void 음수_여러_개_입력_시_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,-2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("13. 커스텀 구분자 사용 시에도 음수(-2)가 있으면 예외가 발생한다.")
    void 커스텀_구분자_사용_시_음수_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\n1;-2;3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // 3. 단일 숫자 및 엣지 케이스 테스트

    @Test
    @DisplayName("5. 구분자 없이 단일 숫자 입력 시 해당 숫자를 출력한다.")
    void 단일_숫자_입력_결과_출력() {
        assertSimpleTest(() -> {
            run("5");
            assertThat(output()).contains("결과 : 5");
        });
    }

    @Test
    @DisplayName("8. 커스텀 구분자 사용 시 단일 숫자 입력(1) 결과를 출력한다.")
    void 커스텀_구분자_사용_단일_숫자() {
        assertSimpleTest(() -> {
            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Test
    @DisplayName("9. 다른 문자(!)를 커스텀 구분자로 사용 시 여러 숫자 합(6)을 출력한다.")
    void 다른_문자_커스텀_구분자_여러_숫자_합() {
        assertSimpleTest(() -> {
            run("//!\\n1!2!3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    @DisplayName("10. 다른 문자($) 커스텀 구분자 사용 시 단일 숫자(9)를 출력한다.")
    void 커스텀_구분자_다른_문자_단일_숫자() {
        assertSimpleTest(() -> {
            run("//$\\n9");
            assertThat(output()).contains("결과 : 9");
        });
    }

    @Test
    @DisplayName("11. 커스텀 구분자 형식이 아니면 기본 구분자만 사용해 합계를 출력한다.")
    void 커스텀_구분자_형식_아님_기본_구분자_사용() {
        assertSimpleTest(() -> {
            run("1,2,3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    @DisplayName("14. 입력값에 공백이 포함되어도 정상적으로 합산된다.")
    void 입력값_공백_포함_정상_처리() {
        assertSimpleTest(() -> {
            // 각 숫자 앞뒤에 공백이 섞여 있어도 정상 동작해야 함
            run(" 1 , 2 : 3 ");
            assertThat(output()).contains("결과 : 6");
        });
    }

    // 4. 혼합 구분자 처리 테스트

    @Test
    @DisplayName("15. 커스텀 구분자가 지정되면 콜론(:)은 커스텀으로, 쉼표(,)는 기본 구분자로 함께 처리된다.")
    void 커스텀_구분자_지정_시_기본_구분자_유지() {
        assertSimpleTest(() -> {
            // "//:\n1:2,3" → 커스텀(:) + 기본(,) 구분자 혼합 사용
            run("//:\\n1:2,3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    // 메인 실행 진입점
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
