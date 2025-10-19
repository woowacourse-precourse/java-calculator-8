package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

public class DelimiterValidatorTest {

    private DelimiterValidator validator;
    private StringCalculator calculator;

    @BeforeEach
    void setUp() {
        validator = new DelimiterValidator();
        calculator = new StringCalculator();
    }

    @Test
    void testCheckBasicDelimiter() {
        assertTrue(validator.checkBasicDelimiter("1,2,3"));
        assertTrue(validator.checkBasicDelimiter("4:5:6"));

        assertFalse(validator.checkBasicDelimiter("1;2;3"));
        assertFalse(validator.checkBasicDelimiter("abc,123"));
        assertFalse(validator.checkBasicDelimiter(""));
    }

    @Test
    void testCustomDelimiter() {
        DelimiterValidator.DelimiterCheckResult result;

        result = validator.checkCustomDelimiter("//;\\n1;2;3");
        assertEquals("1;2;3", result.getText());
        assertEquals(Pattern.quote(";"), result.getDelimiter());
    }

    @Test
    void testCustomDelimiterThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> validator.checkCustomDelimiter("1;2;3"));
        assertThrows(IllegalArgumentException.class, () -> validator.checkCustomDelimiter("//;\\n"));
        assertThrows(IllegalArgumentException.class, () -> validator.checkCustomDelimiter("//;\\n1,2,3"));
        assertThrows(IllegalArgumentException.class, () -> validator.checkCustomDelimiter("//;\\n1;a;3"));
    }

    @Test
    void testCheckPositiveValidNumbers() {
        assertDoesNotThrow(() -> validator.checkPositive("4:5:6", ":"));
        assertDoesNotThrow(() -> validator.checkPositive("10;20;30", Pattern.quote(";")));
    }

    @Test
    void testCheckPositiveZeroNumber() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> validator.checkPositive("1,0,3", ","));
        assertEquals("0 and negative number not permitted", ex.getMessage());
    }

    @Test
    void testCheckPositiveNegativeNumber() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> validator.checkPositive("1,-2,3", ","));
        assertEquals("0 and negative number not permitted", ex.getMessage());
    }

    @Test
    void testCheckPositiveInvalidNumberFormat() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> validator.checkPositive("1,a,3", ","));
        assertEquals("NumberFormat error", ex.getMessage());
    }

    @Test
    void testValidateCustomDelimiter() {
        DelimiterValidator validator = new DelimiterValidator();

        DelimiterResult result = validator.validate("//;\\n1;2;3");

        assertEquals("1;2;3", result.getText());
        assertEquals(Pattern.quote(";"), result.getDelimiter());
        assertTrue(result.isCustom());
    }

    @Test
    void testValidateBasicDelimiter() {
        DelimiterValidator validator = new DelimiterValidator();
        DelimiterResult result = validator.validate("1,2:3");

        assertEquals("1,2:3", result.getText());
        assertEquals(",|:", result.getDelimiter());
        assertFalse(result.isCustom());
    }

    @Test
    void testValidateThrowsInvalidInput() {
        DelimiterValidator validator = new DelimiterValidator();

        assertThrows(IllegalArgumentException.class,
                () -> validator.validate("1;2;3"));
    }

    @Test
    void testEmptyString() {
        assertEquals(0, calculator.add(""));
    }

    @Test
    void testBasicDelimiterSum() {
        assertEquals(6, calculator.add("1,2:3"));
    }

    @Test
    void testCustomDelimiterSum() {
        assertEquals(6, calculator.add("//;\\n1;2;3"));
    }

    @Test
    void testInvalidInput() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.add("1;2,3"));
    }

    @Test
    void testNegativeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.add("1,-2,3"));
    }
}
