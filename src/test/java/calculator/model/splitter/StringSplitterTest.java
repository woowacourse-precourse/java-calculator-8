package calculator.model.splitter;

import calculator.model.delimiter.DelimiterResolver;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StringSplitterExceptionTest {

    private final StringSplitter splitter = new StringSplitter(new DelimiterResolver());

    @Test
    @DisplayName("후행 구분자(빈 토큰) → 예외")
    void throws_whenTrailingDelimiter() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> splitter.split("1,")
        );
        assertTrue(ex.getMessage().contains("빈 토큰이 포함되어 있습니다."));
    }

    @Test
    @DisplayName("연속 구분자(빈 토큰) → 예외")
    void throws_whenConsecutiveDelimiters() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> splitter.split("1,,2")
        );
        assertTrue(ex.getMessage().contains("빈 토큰이 포함되어 있습니다."));
    }

    @Test
    @DisplayName("숫자가 아닌 값 포함 → 예외")
    void throws_whenNonNumericToken() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> splitter.split("1,a")
        );
        assertTrue(ex.getMessage().contains("숫자가 아닌 값이 포함되어 있습니다: "));
    }

    @Test
    @DisplayName("0 포함 → 예외(양수만 허용)")
    void throws_whenZeroIncluded() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> splitter.split("0,2")
        );
        assertTrue(ex.getMessage().contains("양수만 허용됩니다: "));
    }

    @Test
    @DisplayName("음수 포함 → 예외(양수만 허용)")
    void throws_whenNegativeIncluded() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> splitter.split("-1,2")
        );
        assertTrue(ex.getMessage().contains("양수만 허용됩니다"));
    }
}
