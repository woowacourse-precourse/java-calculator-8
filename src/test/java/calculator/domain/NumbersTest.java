package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NumbersTest {

    @Test
    @DisplayName("빈 문자열이면 0")
    void 빈_문자열_합계() {
        Numbers numbers = new Numbers(new String[0]);

        assertThat(numbers.sum()).isEqualTo(0);
    }

    @Test
    @DisplayName("단일 숫자 합계")
    void 단일_숫자_합계() {
        Numbers numbers = new Numbers(new String[]{"1"});

        assertThat(numbers.sum()).isEqualTo(1);
    }

    @Test
    @DisplayName("여러 숫자 합계")
    void 여러_숫자_합계() {
        Numbers numbers = new Numbers(new String[]{"1", "2", "3"});

        assertThat(numbers.sum()).isEqualTo(6);
    }

    @Test
    @DisplayName("0을 포함한 합계")
    void 영_포함_합계() {
        Numbers numbers = new Numbers(new String[]{"0", "1", "2"});

        assertThat(numbers.sum()).isEqualTo(3);
    }

    @Test
    @DisplayName("큰 숫자 합계")
    void 큰_숫자_합계() {
        Numbers numbers = new Numbers(new String[]{"100", "200", "300"});

        assertThat(numbers.sum()).isEqualTo(600);
    }

    @Test
    @DisplayName("음수 포함 시 예외")
    void 음수_예외() {
        String[] tokens = {"-1", "2"};

        assertThatThrownBy(() -> new Numbers(tokens))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("비숫자 토큰 예외")
    void 비숫자_예외() {
        String[] tokens = {"1", "a"};

        assertThatThrownBy(() -> new Numbers(tokens))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 문자열 토큰 예외")
    void 빈_문자열_토큰_예외() {
        String[] tokens = {"1", "", "2"};

        assertThatThrownBy(() -> new Numbers(tokens))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
