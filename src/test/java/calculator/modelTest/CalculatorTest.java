package calculator.modelTest; // SeparatorTest와 동일한 패키지로 가정

import calculator.model.Calculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("여러 숫자가 포함된 리스트의 합계 계산")
    void add_WithMultipleNumbers() {
        List<Integer> numbers = List.of(1, 2, 3);
        int expected = 6;
        
        int result = calculator.add(numbers);
        
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("빈 리스트의 합계는 0을 반환 (\"\")")
    void add_WithEmptyList() {
        // Separator가 "" 또는 null을 입력받으면 빈 리스트를 반환합니다.
        List<Integer> emptyList = List.of(); 
        int expected = 0;
        
        int result = calculator.add(emptyList);
        
        // 이 테스트는 "" => 0 요구사항을 최종적으로 만족시키는지 검증합니다.
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("숫자가 하나만 있는 리스트의 합계 계산")
    void add_WithSingleNumber() {
        List<Integer> singleNumberList = List.of(5);
        int expected = 5;
        
        int result = calculator.add(singleNumberList);
        
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("0이 포함된 리스트의 합계 계산")
    void add_WithZeroIncluded() {
        List<Integer> numbersWithZero = List.of(1, 0, 3, 2);
        int expected = 6;
        
        int result = calculator.add(numbersWithZero);
        
        assertEquals(expected, result);
    }
}