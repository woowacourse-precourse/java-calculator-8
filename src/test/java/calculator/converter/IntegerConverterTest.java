package calculator.converter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class IntegerConverterTest {

    private final IntegerConverter converter = new IntegerConverter();

    @Test
    @DisplayName("[ERROR] 음수가 있으면, 예외가 발생한다.")
    void negative_throw_exception() {
        // given
        String[] split = {"-12", "12", "-48"};

        // when & then
        assertThatThrownBy(() -> converter.getNumbers(split))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 음수는 계산할 수 없습니다.");
    }

    @Test
    @DisplayName("[ERROR] 숫자가 아닌 문자가 있으면, 예외가 발생한다.")
    void not_number_throw_exception() {
        // given
        String[] split = {")", "645", "8"};

        // when & then
        assertThatThrownBy(() -> converter.getNumbers(split))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 숫자가 아닌 문자가 입력되었습니다");
    }


    @Test
    @DisplayName("[SUCCESS] 모두 0 또는 양의 정수이 경우, List<Integer>로 변환 후 반환한다")
    void all_numbers_are_non_negative() {
        // given
        String[] split = {"092", "645", "8"};

        // when
        List<Integer> numbers = converter.getNumbers(split);

        // then
        assertThat(numbers).isEqualTo(List.of(92, 645, 8));
    }
}