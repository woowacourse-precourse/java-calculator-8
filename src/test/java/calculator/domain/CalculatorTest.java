package calculator.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    public static final Calculator calculator = new Calculator();

    @Test
    @DisplayName("계산기는 정수 리스트를 입력 받아 이를 더할 수 있다.")
    void should_add_integers() {
        int result = calculator.add(List.of(1, 2, 3, 4, 5));
        assertEquals(15, result);
    }

    @Test
    @DisplayName("빈 리스트가 입력되면 예외가 발생한다.")
    void should_throw_exception_for_empty_list() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.add(List.of());
        });
    }

    @Test
    @DisplayName("null 리스트가 입력되면 예외가 발생한다.")
    void should_throw_exception_for_null_list() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.add(null);
        });
    }

    @Test
    @DisplayName("음수가 포함되면 예외가 발생한다.")
    void should_throw_exception_for_negative_numbers() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.add(List.of(1, -2, 3));
        });
    }

    @Test
    @DisplayName("숫자를 더하던 중 오버플로우가 발생하면 예외를 던진다.")
    void should_throw_exception_on_overflow() {
        assertThrows(IllegalStateException.class, () -> {
            calculator.add(List.of(Integer.MAX_VALUE, 1));
        });
    }

    @Test
    @DisplayName("계산기는 단일 숫자 리스트를 더할 수 있다.")
    void should_add_single_integer() {
        int result = calculator.add(List.of(42));
        assertEquals(42, result);
    }

    @Test
    @DisplayName("계산기는 null이 포함된 리스트를 입력 받으면 예외를 던진다.")
    void should_throw_exception_for_null_in_list() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Calculator().add(Arrays.asList(1, null, 2));
        });
    }

}