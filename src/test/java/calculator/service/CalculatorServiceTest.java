package model.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import model.domain.Number;
import model.domain.Numbers;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class CalculatorServiceTest {

    private Numbers numbersOf(String... raws) {
        List<Number> list = Arrays.stream(raws)
                .map(Number::new)
                .collect(Collectors.toList());
        return new Numbers(list);
    }

    @Nested
    class sum_메서드_동작 {

        @Test
        void 여러_양수와_정수_소수를_합산하면_합계를_반환한다() {
            // given
            Numbers values = numbersOf("1.2", "3.30", "5.50", "1");
            CalculatorService cs = new CalculatorService(values);
            // when
            Number result = cs.sum();
            // then
            assertEquals("11", result.toString());
        }

        @Test
        void 하나만_있어도_그_값을_그대로_반환한다() {
            // given
            Numbers values = numbersOf("0.1200");
            CalculatorService cs = new CalculatorService(values);
            // when
            Number result = cs.sum();
            // then
            assertEquals("0.12", result.toString());
        }

        @Test
        void 매우_작은_소수_정밀도도_정확히_합산한다() {
            // given
            Numbers values = numbersOf("0.0001", "0.0002"); // = 0.0003
            CalculatorService sut = new CalculatorService(values);
            // when
            Number result = sut.sum();
            // then
            assertEquals("0.0003", result.toString());
        }

    }
}
