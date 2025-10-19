package calculator.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import calculator.common.ErrorMessage;
import calculator.utils.ValidatorUtil;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ValidatorUtilTest {

    @Test
    @DisplayName("requireNonNull: null이면 예외 발생")
    void requireNonNull_null_throws() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ValidatorUtil.requireNonNull(null));
        assertEquals(ErrorMessage.NULL_INPUT.getMessage(), ex.getMessage());
    }

    @Test
    @DisplayName("requireNonNull: null이 아니면 통과")
    void requireNonNull_nonNull_ok() {
        assertDoesNotThrow(() -> ValidatorUtil.requireNonNull("abc"));
    }

    @Test
    @DisplayName("requireValidHeader: //로 시작했지만 매치 안되면 예외")
    void requireValidHeader_invalidHeader_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> ValidatorUtil.requireValidHeader(true, false));
    }

    @Test
    @DisplayName("requireValidHeader: 정상 매치면 통과")
    void requireValidHeader_valid_ok() {
        assertDoesNotThrow(() -> ValidatorUtil.requireValidHeader(true, true));
        assertDoesNotThrow(() -> ValidatorUtil.requireValidHeader(false, false));
    }

    @Test
    @DisplayName("validateCustomDelimiter: 숫자 포함 시 예외 발생")
    void validateCustomDelimiter_containsDigit_throws() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ValidatorUtil.validateCustomDelimiter("a1b"));
        assertTrue(ex.getMessage().contains("숫자는 사용할 수 없습니다"));
    }

    @Test
    @DisplayName("validateCustomDelimiter: 공백이거나 null이면 통과")
    void validateCustomDelimiter_blankOrNull_ok() {
        assertDoesNotThrow(() -> ValidatorUtil.validateCustomDelimiter(""));
        assertDoesNotThrow(() -> ValidatorUtil.validateCustomDelimiter("   "));
        assertDoesNotThrow(() -> ValidatorUtil.validateCustomDelimiter(null));
    }

    @Test
    @DisplayName("validateNumeric: dot이 구분자면 정수만 허용")
    void validateNumeric_dotIsDelimiter_integersOnly() {
        assertDoesNotThrow(() -> ValidatorUtil.validateNumeric("123", true));
        assertThrows(IllegalArgumentException.class,
                () -> ValidatorUtil.validateNumeric("1.23", true));
    }

    @Test
    @DisplayName("validateNumeric: dot이 구분자가 아니면 소수 허용")
    void validateNumeric_dotNotDelimiter_decimalsAllowed() {
        assertDoesNotThrow(() -> ValidatorUtil.validateNumeric("3.14", false));
        assertDoesNotThrow(() -> ValidatorUtil.validateNumeric("-2.5", false));
    }

    @Test
    @DisplayName("validateNumeric: 빈 문자열이면 예외 발생")
    void validateNumeric_blank_throws() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ValidatorUtil.validateNumeric(" ", false));
        assertTrue(ex.getMessage().contains("빈 문자열"));
    }

    @Test
    @DisplayName("validateSpaceUsage: 공백이 있는데 구분자로 등록 안되면 예외")
    void validateSpaceUsage_unregisteredSpace_throws() {
        Set<String> delims = Set.of(",", ":");
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ValidatorUtil.validateSpaceUsage("1 2", delims));
        assertEquals(ErrorMessage.INVALID_NUMBER_TOKEN.getMessage(), ex.getMessage());
    }

    @Test
    @DisplayName("validateSpaceUsage: 공백이 등록되어 있으면 통과")
    void validateSpaceUsage_spaceRegistered_ok() {
        Set<String> delims = Set.of(",", ":", " ");
        assertDoesNotThrow(() -> ValidatorUtil.validateSpaceUsage("1 2", delims));
    }

    @Test
    @DisplayName("validateSpaceUsage: 공백이 없거나 빈 문자열이면 통과")
    void validateSpaceUsage_blank_ok() {
        Set<String> delims = Set.of(",", ":");
        assertDoesNotThrow(() -> ValidatorUtil.validateSpaceUsage("", delims));
        assertDoesNotThrow(() -> ValidatorUtil.validateSpaceUsage("123", delims));
    }
}
