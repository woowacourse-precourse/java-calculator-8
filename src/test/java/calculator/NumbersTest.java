package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NumbersTest {
    @Test
    @DisplayName("문자열이 들어왔을 때 숫자로 변환한 뒤 합을 반환한다.")
    void sum_stringNumbers() {
        Numbers numbers = new Numbers(new String[]{"25", "50", "25"});

        assertThat(numbers.sum()).isEqualTo(100);
    }

    @Test
    @DisplayName("음수가 들어왔을 때 IllegalArgumentException을 발생시킨다.")
    void create_withNegativeNumber() {
        String[] input = {"-1", "2", "3"};

        assertThatThrownBy(() -> new Numbers(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
