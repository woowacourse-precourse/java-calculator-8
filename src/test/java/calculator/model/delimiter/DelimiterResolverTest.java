package calculator.model.delimiter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DelimiterResolverExceptionTest {

    private final DelimiterResolver resolver = new DelimiterResolver();

    @Test
    @DisplayName("커스텀 헤더에 개행 누락 → 예외")
    void throws_whenMissingNewline() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> resolver.resolve("//;1;2")
        );
        assertTrue(ex.getMessage().contains("잘못된 구분자 형식입니다."));
    }

    @Test
    @DisplayName("커스텀 구분자 비어 있음 → 예외")
    void throws_whenEmptyDelimiter() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> resolver.resolve("//\\n1;2")
        );
        assertTrue(ex.getMessage().contains("커스텀 구분자가 비어 있습니다."));
    }

    @Test
    @DisplayName("커스텀 구분자 길이 ≠ 1 → 예외")
    void throws_whenDelimiterLengthNotOne() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> resolver.resolve("//;;\\n1;2")
        );
        assertTrue(ex.getMessage().contains("커스텀 구분자는 1글자여야 합니다."));
    }

    @Test
    @DisplayName("본문(blank) → 예외")
    void throws_whenNumbersBlank() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> resolver.resolve("//;\\n   ")
        );
        assertTrue(ex.getMessage().contains("숫자 본문이 비어 있습니다."));
    }
}
