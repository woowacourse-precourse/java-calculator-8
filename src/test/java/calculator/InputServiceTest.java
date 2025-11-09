package calculator;

import calculator.service.InputService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class InputServiceTest {

    private final InputService inputService = new InputService();

    @Test
    void 문자열_숫자_추출_테스트() {
        String input1 = "1,2:3";
        String input2 = "//;\\n1;2:3";

        Assertions.assertEquals(inputService.getNumbers(input1), List.of(1, 2, 3));
        Assertions.assertEquals(inputService.getNumbers(input2), List.of(1, 2, 3));
    }

    @Test
    void 문자열_숫자_변환_에러() {
        String input = "//;\\n1;2;3a";

        Assertions.assertThrows(IllegalArgumentException.class, () -> inputService.getNumbers(input));
    }

    @Test
    void 커스텀_구분자_에러() {
        String input = "//;;\\n1;2;3";

        Assertions.assertThrows(IllegalArgumentException.class, () -> inputService.getNumbers(input));
    }

    @Test
    void 양수가_아닌_숫자_에러() {
        String input = "1,-2:3";

        Assertions.assertThrows(IllegalArgumentException.class, () -> inputService.getNumbers(input));
    }
}
