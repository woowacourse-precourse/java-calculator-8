package calculator.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    @DisplayName("계산기 객체를 성공적으로 생성할 수 있다.")
    void should_create_calculator() {
        Calculator calculator = new Calculator();
    }

    @Test
    @DisplayName("계산기는 정수 리스트를 입력 받아 이를 더할 수 있다.")
    void should_add_integers() {
        Calculator calculator = new Calculator();
        int result = calculator.add(List.of(1, 2, 3, 4, 5));
        assertEquals(15, result);
    }

    @Test
    @DisplayName("계산기는 빈 리스트를 입력 받으면 0을 반환한다.")
    void should_return_zero_for_empty_list() {
        Calculator calculator = new Calculator();
        int result = calculator.add(List.of());
        assertEquals(0, result);
    }

    @Test
    @DisplayName("계산기는 음수를 포함한 리스트를 더할 수 있다.")
    void should_add_integers_with_negatives() {
        Calculator calculator = new Calculator();
        int result = calculator.add(List.of(-1, -2, 3, 4));
        assertEquals(4, result);
    }

    @Test
    @DisplayName("숫자를 더하던 중 오버플로우가 발생하면 예외를 던진다.")
    void should_throw_exception_on_overflow() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalStateException.class, () -> {
            calculator.add(List.of(Integer.MAX_VALUE, 1));
        });
    }

    @Test
    @DisplayName("숫자를 더하던 중 언더플로우가 발생하면 예외를 던진다.")
    void should_throw_exception_on_underflow() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalStateException.class, () -> {
            calculator.add(List.of(Integer.MIN_VALUE, -1));
        });
    }

    @Test
    @DisplayName("계산기는 단일 숫자 리스트를 더할 수 있다.")
    void should_add_single_integer() {
        Calculator calculator = new Calculator();
        int result = calculator.add(List.of(42));
        assertEquals(42, result);
    }

}