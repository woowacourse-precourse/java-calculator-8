package calculator.calculate;

import calculator.input.Numbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

/**
 * <h2>Numbers 테스트</h2>
 * Numbers 클래스의 숫자 파싱, 검증 기능을 테스트합니다.
 *
 * @author Jaeik
 * @since 2025.10.15
 */
class NumbersTest {

    @Test
    @DisplayName("일반 숫자 파싱 테스트 (double)")
    void 일반_숫자_파싱_테스트() {
        // given
        String[] tokens = {"1", "2.5", "10", "100.5"};

        // when
        Numbers result = Numbers.parse(tokens);

        // then
        assertThat(result.numbers()).hasSize(4);
        assertThat(result.numbers()[0]).isEqualTo(1.0);
        assertThat(result.numbers()[1]).isEqualTo(2.5);
        assertThat(result.numbers()[2]).isEqualTo(10.0);
        assertThat(result.numbers()[3]).isEqualTo(100.5);
    }


    @Test
    @DisplayName("큰 숫자 파싱 테스트 (BigDecimal)")
    void 큰_숫자_파싱_테스트() {
        // given
        String[] tokens = {"123456789012345", "999999999999999"};

        // when
        Numbers result = Numbers.parse(tokens);

        // then
        assertThat(result.numbers()).hasSize(2);
        assertThat(result.numbers()[0]).isInstanceOf(BigDecimal.class);
        assertThat(result.numbers()[0]).isEqualTo(new BigDecimal("123456789012345"));
        assertThat(result.numbers()[1]).isInstanceOf(BigDecimal.class);
        assertThat(result.numbers()[1]).isEqualTo(new BigDecimal("999999999999999"));
        assertThat(result.isBigDecimal()).isTrue();
    }

    @Test
    @DisplayName("공백 처리 테스트")
    void 공백_처리_테스트() {
        // given
        String[] tokens = {"1", "  ", "2", ""};

        // when
        Numbers result = Numbers.parse(tokens);

        // then
        assertThat(result.numbers()).hasSize(4);
        assertThat(result.numbers()[0]).isEqualTo(1.0);
        assertThat(result.numbers()[1]).isEqualTo(0.0);
        assertThat(result.numbers()[2]).isEqualTo(2.0);
        assertThat(result.numbers()[3]).isEqualTo(0.0);
    }

    @Test
    @DisplayName("양수 검증 테스트 - 음수 입력")
    void 양수_검증_테스트_음수() {
        // given
        String[] tokens = {"1", "-2", "3"};

        // when & then
        assertThatThrownBy(() -> Numbers.parse(tokens))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("양수만 입력할 수 있습니다.");
    }

    @Test
    @DisplayName("양수 검증 테스트 - 0 입력")
    void 양수_검증_테스트_0_입력() {
        // given
        String[] tokens = {"1", "0", "3"};

        // when & then
        assertThatThrownBy(() -> Numbers.parse(tokens))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("양수만 입력할 수 있습니다.");
    }

    @Test
    @DisplayName("double 최대값 초과 테스트")
    void double_최대값_초과_테스트() {
        // given
        String maxValue = String.valueOf(Double.MAX_VALUE);
        String overMaxValue = maxValue + "0"; // Double.MAX_VALUE * 10

        String[] tokens = {overMaxValue};

        // when & then
        assertThatThrownBy(() -> Numbers.parse(tokens))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("double의 최댓값을 초과하는 숫자는 입력할 수 없습니다.");
    }

    @Test
    @DisplayName("BigDecimal 양수 검증 테스트 - 0 여러개 입력")
    void BigDecimal_양수_검증_테스트_0_여러개_입력() {
        // given
        String[] tokens = {"000000000000000"}; // 15자리 0

        // when & then
        assertThatThrownBy(() -> Numbers.parse(tokens))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("양수만 입력할 수 있습니다.");
    }

    @Test
    @DisplayName("BigDecimal 양수 검증 테스트 - 실패")
    void BigDecimal_양수_검증_테스트_실패() {
        // given
        String[] tokens = {"-123456789012345"};

        // when & then
        assertThatThrownBy(() -> Numbers.parse(tokens))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("양수만 입력할 수 있습니다.");
    }

    @Test
    @DisplayName("잘못된 숫자 형식 예외 테스트")
    void 잘못된_숫자_형식_예외_테스트() {
        // given
        String[] tokens = {"1", "abc", "3"};

        // when & then
        assertThatThrownBy(() -> Numbers.parse(tokens))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자 형식이 맞지 않습니다.");
    }

    @Test
    @DisplayName("소수점 숫자 테스트")
    void 소수점_숫자_테스트() {
        // given
        String[] tokens = {"1.5", "2.7", "3.14159"};

        // when
        Numbers result = Numbers.parse(tokens);

        // then
        assertThat(result.numbers()).hasSize(3);
        assertThat(result.numbers()[0]).isEqualTo(1.5);
        assertThat(result.numbers()[1]).isEqualTo(2.7);
        assertThat(result.numbers()[2]).isEqualTo(3.14159);
    }

    @Test
    @DisplayName("혼합 배열 테스트 (double + BigDecimal)")
    void 혼합_배열_테스트() {
        // given
        String[] tokens = {"1", "123456789012345", "5.5"};

        // when
        Numbers result = Numbers.parse(tokens);

        // then
        assertThat(result.numbers()).hasSize(3);
        assertThat(result.numbers()[0]).isInstanceOf(Double.class);
        assertThat(result.numbers()[1]).isInstanceOf(BigDecimal.class);
        assertThat(result.numbers()[2]).isInstanceOf(Double.class);
        assertThat(result.isBigDecimal()).isTrue();
    }

    @Test
    @DisplayName("경계값 테스트 - 정확히 15자리")
    void 경계값_테스트_15자리() {
        // given
        String[] tokens = {"123456789012345"}; // 정확히 15자리

        // when
        Numbers result = Numbers.parse(tokens);

        // then
        assertThat(result.numbers()[0]).isInstanceOf(BigDecimal.class);
        assertThat(result.numbers()[0]).isEqualTo(new BigDecimal("123456789012345"));
        assertThat(result.isBigDecimal()).isTrue();
    }

    @Test
    @DisplayName("경계값 테스트 - 14자리")
    void 경계값_테스트_14자리() {
        // given
        String[] tokens = {"12345678901234"}; // 14자리

        // when
        Numbers result = Numbers.parse(tokens);

        // then
        assertThat(result.numbers()[0]).isInstanceOf(Double.class);
        assertThat(result.numbers()[0]).isEqualTo(12345678901234.0);
        assertThat(result.isBigDecimal()).isFalse();
    }
}