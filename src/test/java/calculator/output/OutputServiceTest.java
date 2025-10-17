package calculator.output;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

/**
 * <h2>OutputService 테스트</h2>
 * OutputService 클래스의 출력 처리 기능을 테스트합니다.
 *
 * @author Jaeik
 * @since 2025.10.17
 */
class OutputServiceTest {

    private OutputService outputService;

    @BeforeEach
    void setUp() {
        outputService = new OutputService();
    }

    @Test
    @DisplayName("Double 정수 출력 테스트")
    void Double_정수_출력_테스트() {
        // given
        Number number = 6.0;

        // when
        String result = outputService.outputProcess(number);

        // then
        assertThat(result).isEqualTo("6");
    }

    @Test
    @DisplayName("Double 소수점 출력 테스트")
    void Double_소수점_출력_테스트() {
        // given
        Number number1 = 6.5;
        Number number2 = 12.6;

        // when
        String result1 = outputService.outputProcess(number1);
        String result2 = outputService.outputProcess(number2);


        // then
        assertThat(result1).isEqualTo("6.5");
        assertThat(result2).isEqualTo("12.6");

    }

    @Test
    @DisplayName("BigDecimal 정수 출력 테스트")
    void BigDecimal_정수_출력_테스트() {
        // given
        Number number1 = new BigDecimal("1234567890123456");
        Number number2 = new BigDecimal("111111111333330111110");
        Number number3 = new BigDecimal("123456789123456789123456789.123456789123456789");


        // when
        String result1 = outputService.outputProcess(number1);
        String result2 = outputService.outputProcess(number2);
        String result3 = outputService.outputProcess(number3);

        // then
        assertThat(result1).isEqualTo("1.234567890123456E15");
        assertThat(result2).isEqualTo("1.1111111133333011111E20");
        assertThat(result3).isEqualTo("1.23456789123456789123456789123456789123456789E26");

    }

    @Test
    @DisplayName("BigDecimal 소수점 출력 테스트")
    void BigDecimal_소수점_출력_테스트() {
        // given
        Number number1 = new BigDecimal("123456789012351.5");
        Number number2 = new BigDecimal("123450000006789012000034005.678");

        // when
        String result1 = outputService.outputProcess(number1);
        String result2 = outputService.outputProcess(number2);

        // then
        assertThat(result1).isEqualTo("1.234567890123515E14");
        assertThat(result2).isEqualTo("1.23450000006789012000034005678E26");
    }


    @Test
    @DisplayName("Double 0 출력 테스트")
    void Double_0_출력_테스트() {
        // given
        Number number = 0.0;

        // when
        String result = outputService.outputProcess(number);

        // then
        assertThat(result).isEqualTo("0");
    }

    @Test
    @DisplayName("BigDecimal 소수점 제거 테스트")
    void BigDecimal_소수점_제거_테스트() {
        // given
        Number number = new BigDecimal("123456789012345.000");

        // when
        String result = outputService.outputProcess(number);

        // then
        assertThat(result).isEqualTo("1.23456789012345E14");
    }

    @Test
    @DisplayName("Double 매우 작은 소수점 출력 테스트")
    void Double_매우_작은_소수점_출력_테스트() {
        // given
        Number number = 0.0001;

        // when
        String result = outputService.outputProcess(number);

        // then
        assertThat(result).isEqualTo("1.0E-4");
    }
}