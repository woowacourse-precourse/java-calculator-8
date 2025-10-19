package calculator.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorServiceTest {
    private StringCalculatorService service;

    @BeforeEach
    void setUp() {
        service = new StringCalculatorService();
    }

    @Test
    @DisplayName("빈 문자열이면 0 반환")
    void 빈_문자열_계산() {
        int result = service.calculate("");

        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("단일 숫자 계산")
    void 단일_숫자_계산() {
        int result = service.calculate("1");

        assertThat(result).isEqualTo(1);
    }

    @Test
    @DisplayName("쉼표 구분자로 계산")
    void 쉼표_구분자_계산() {
        int result = service.calculate("1,2");

        assertThat(result).isEqualTo(3);
    }

    @Test
    @DisplayName("콜론 구분자로 계산")
    void 콜론_구분자_계산() {
        int result = service.calculate("1:2:3");

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("혼합 구분자로 계산")
    void 혼합_구분자_계산() {
        int result = service.calculate("1,2:3");

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("커스텀 구분자로 계산")
    void 커스텀_구분자_계산() {
        int result1 = service.calculate("//;\n1;2;3");
        int result2 = service.calculate("//|\n1|2|3");

        assertThat(result1).isEqualTo(6);
        assertThat(result2).isEqualTo(6);
    }

    @Test
    @DisplayName("큰 숫자 계산")
    void 큰_숫자_계산() {
        int result = service.calculate("100,200,300");

        assertThat(result).isEqualTo(600);
    }

    @Test
    @DisplayName("음수 입력 시 예외")
    void 음수_예외() {
        assertThatThrownBy(() -> service.calculate("-1,2"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("비숫자 입력 시 예외")
    void 비숫자_예외() {
        assertThatThrownBy(() -> service.calculate("1,a"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("잘못된 포맷 입력 시 예외")
    void 잘못된_포맷_예외() {
        assertThatThrownBy(() -> service.calculate("1,2,"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.calculate("1,,2"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("잘못된 커스텀 구분자 포맷 예외")
    void 잘못된_커스텀_구분자_포맷_예외() {
        assertThatThrownBy(() -> service.calculate("//\n1,2"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.calculate("//;\n"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
