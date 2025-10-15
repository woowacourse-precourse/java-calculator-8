package calculator.view;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ResultFormatterTest {
    @Test
    void 계산결과_출력_포멧_테스트() {
        assertEquals("결과 : 6", ResultFormatter.format(6));
        assertEquals("결과 : 0", ResultFormatter.format(0));
        assertEquals("결과 : 123", ResultFormatter.format(123));
    }
}
