package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

public class DelimiterValidatorTest {

    private DelimiterValidator validator;

    @BeforeEach
    void setUp() {
        validator = new DelimiterValidator();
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

        result = validator.checkCustomDelimiter("//;\n1;2;3");
        assertEquals("1;2;3", result.getText());
        assertEquals(Pattern.quote(";"), result.getDelimiter());
    }

    @Test
    void testCustomDelimiterThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> validator.checkCustomDelimiter("1;2;3"));
        assertThrows(IllegalArgumentException.class, () -> validator.checkCustomDelimiter("//;\n"));
        assertThrows(IllegalArgumentException.class, () -> validator.checkCustomDelimiter("//;\n1,2,3"));
        assertThrows(IllegalArgumentException.class, () -> validator.checkCustomDelimiter("//;\n1;a;3"));
    }
}
