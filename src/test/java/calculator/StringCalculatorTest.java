package calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringCalculatorTest {

    @Test
    void 빈문자열_0을_반환() {
        // given
        String input = "";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(0, sum);
    }

    @Test
    void 쉼표_구분자_합산_세개() {
        // given
        String input = "1,2,3";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(6, sum);
    }

    @Test
    void 콜론_구분자_합산() {
        // given
        String input = "1:2:3";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(6, sum);
    }

    @Test
    void 혼합_구분자_합산() {

        // given
        String input = "1,2:3";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(6, sum);
    }

    @Test
    void 커스텀_구분자_세미콜론_합산() {
        // given
        String input = "//;\n1;2;3";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(6, sum);
    }

    @Test
    void 커스텀_구분자_단일값() {
        // given
        String input = "//;\n1";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(1, sum);
    }
    @Test
    void 음수면_예외() {
        // given
        String input = "1,-2,3";
        // when & then
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add(input));
    }

    @Test
    void 영이_포함되면_예외() {
        // given
        String input = "0,1";
        // when & then
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add(input));
    }

    @Test
    void 비숫자면_예외() {
        // given
        String input = "1,a";
        // when & then
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add(input));
    }

    @Test
    void 빈토큰_예외() {
        // given
        String input = "1,,2";
        // when & then
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add(input));
    }

    @Test
    void 내부공백_예외() {
        // given
        String input = "1, 2";
        // when & then
        assertThrows(IllegalArgumentException.class, () -> StringCalculator.add(input));
    }

    @Test
    void 커스텀_구분자_리터럴_백슬래시n_지원() {
        // given
        String input = "//;\\n1;2;3";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(6, sum);
    }
}