package calculator;

import calculator.service.StringService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class StringServiceTest {

    private static final StringService stringService = new StringService();

    @Test
    void 문자열_숫자_추출_테스트() {
        String input1 = "1,2:3";
        String input2 = "//;\\n1;2:3";

        Assertions.assertEquals(stringService.getNumbersFromString(input1), List.of(1, 2, 3));
        Assertions.assertEquals(stringService.getNumbersFromString(input2), List.of(1, 2, 3));
    }

    @Test
    void 문자열_숫자_변환_에러() {
        String input = "//;\\n1;2;3a";

        Assertions.assertThrows(IllegalArgumentException.class, () -> stringService.getNumbersFromString(input));
    }

    @Test
    void 커스텀_구분자_에러() {
        String input = "//;;\\n1;2;3";

        Assertions.assertThrows(IllegalArgumentException.class, () -> stringService.getNumbersFromString(input));
    }

    @Test
    void 양수가_아닌_숫자_에러() {
        String input = "1,-2:3";

        Assertions.assertThrows(IllegalArgumentException.class, () -> stringService.getNumbersFromString(input));
    }
}
