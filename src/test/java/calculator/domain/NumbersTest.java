package calculator.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class NumbersTest {
    @Test
    void 숫자의_합계_반환() {
        Numbers numbers = new Numbers(List.of(1, 2, 3));
        int sum = numbers.sum();
        assertThat(sum).isEqualTo(6);
    }
}