package calculator;

import calculator.service.CalculatorService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CalculatorServiceTest {

    private final static CalculatorService calculatorService = new CalculatorService();

    @Test
    void 덧셈_테스트() {
        List<Integer> numbers = List.of(1, 2, 3);

        Assertions.assertEquals(6, calculatorService.sumOfNumbers(numbers));
    }
}
