package calculator.output;

import calculator.calculate.CalculateService;
import calculator.input.Numbers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

/**
 * <h2>CalculateService 테스트</h2>
 * CalculateService 클래스의 계산 기능을 테스트합니다.
 *
 * @author Jaeik
 * @since 2025.10.15
 */
class CalculateServiceTest {

    private CalculateService calculateService;

    @BeforeEach
    void setUp() {
        calculateService = new CalculateService();
    }

    @Test
    @DisplayName("기본 double 계산 테스트")
    void 기본_double_계산_테스트() {
        // given
        Number[] numbers = {1.0, 2.0, 3.0};
        Numbers numbersObj = new Numbers(numbers, false);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result).isInstanceOf(Double.class);
        assertThat(result.doubleValue()).isEqualTo(6.0);
    }

    @Test
    @DisplayName("BigDecimal 계산 테스트")
    void BigDecimal_계산_테스트() {
        // given
        Number[] numbers = {
                new BigDecimal("123456789012345"),
                new BigDecimal("987654321098765")
        };
        Numbers numbersObj = new Numbers(numbers, true);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result).isInstanceOf(BigDecimal.class);
        assertThat(result).isEqualTo(new BigDecimal("1111111110111110"));
    }

    @Test
    @DisplayName("동적 BigDecimal 전환 테스트 - 계산 중 15자리 초과")
    void 동적_BigDecimal_전환_테스트() {
        // given
        Number[] numbers = {9999999999999.0, 1.0, 1.0, 1.0};
        Numbers numbersObj = new Numbers(numbers, false);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result).isInstanceOf(BigDecimal.class);
        assertThat(result).isEqualTo(new BigDecimal("10000000000002.0"));
    }

    @Test
    @DisplayName("혼합 배열 계산 테스트 - Double과 BigDecimal")
    void 혼합_배열_계산_테스트() {
        // given
        Number[] numbers = {
                1.0,
                new BigDecimal("123456789012345"),
                5.5
        };
        Numbers numbersObj = new Numbers(numbers, true);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result).isInstanceOf(BigDecimal.class);
        assertThat(result).isEqualTo(new BigDecimal("123456789012351.5"));
    }

    @Test
    @DisplayName("0.0 포함 배열 계산 테스트")
    void 영_포함_배열_계산_테스트() {
        // given
        Number[] numbers = {1.0, 0.0, 2.0, 0.0, 3.0};
        Numbers numbersObj = new Numbers(numbers, false);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result).isInstanceOf(Double.class);
        assertThat(result.doubleValue()).isEqualTo(6.0);
    }

    @Test
    @DisplayName("단일 숫자 계산 테스트 - double")
    void 단일_숫자_계산_테스트_double() {
        // given
        Number[] numbers = {42.5};
        Numbers numbersObj = new Numbers(numbers, false);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result).isInstanceOf(Double.class);
        assertThat(result.doubleValue()).isEqualTo(42.5);
    }

    @Test
    @DisplayName("단일 숫자 계산 테스트 - BigDecimal")
    void 단일_숫자_계산_테스트_BigDecimal() {
        // given
        Number[] numbers = {new BigDecimal("123456789012345")};
        Numbers numbersObj = new Numbers(numbers, true);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result).isInstanceOf(BigDecimal.class);
        assertThat(result).isEqualTo(new BigDecimal("123456789012345"));
    }

    @Test
    @DisplayName("소수점 계산 테스트")
    void 소수점_계산_테스트() {
        // given
        Number[] numbers = {1.5, 2.7, 3.14, 5.26};
        Numbers numbersObj = new Numbers(numbers, false);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result).isInstanceOf(Double.class);
        assertThat(result.doubleValue()).isEqualTo(12.6, within(0.0001));
    }

    @Test
    @DisplayName("경계값 테스트 - 14자리 숫자")
    void 경계값_테스트_14자리() {
        // given
        Number[] numbers = {12345678901234.0, 1.0};
        Numbers numbersObj = new Numbers(numbers, false);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result.doubleValue()).isEqualTo(12345678901235.0);
    }

    @Test
    @DisplayName("경계값 테스트 - 15자리 숫자")
    void 경계값_테스트_15자리() {
        // given
        Number[] numbers = {
                new BigDecimal("123456789012345"),
                new BigDecimal("1")
        };
        Numbers numbersObj = new Numbers(numbers, true);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result).isInstanceOf(BigDecimal.class);
        assertThat(result).isEqualTo(new BigDecimal("123456789012346"));
    }

    @Test
    @DisplayName("빈 배열은 아니지만 모두 0인 경우")
    void 모두_영인_경우() {
        // given - 실제로는 양수만 입력 가능하지만 공백 처리로 0.0이 들어올 수 있음
        Number[] numbers = {0.0, 0.0, 0.0};
        Numbers numbersObj = new Numbers(numbers, false);

        // when
        Number result = calculateService.processCalculate(numbersObj);

        // then
        assertThat(result).isInstanceOf(Double.class);
        assertThat(result.doubleValue()).isEqualTo(0.0);
    }
}
