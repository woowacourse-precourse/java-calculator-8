package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ExtractorTest {

    @ParameterizedTest
    @ValueSource(strings = {"//-\\n1,2,3", "//-\\n1", "//-\\n"})
    void 구분자를_추출한다(String input) throws Exception {
        //given
        Extractor extractor = new Extractor();

        //when
        Delimiter delimiter = extractor.extractDelimiter(input);

        //then
        assertEquals("-", delimiter.getCustomDelimiter());
    }

    @Test
    void 구분자가_없을_때_구분자를_추출하려고하면_예외를_던진다() throws Exception {
        String input = "1,2,3";
        Extractor extractor = new Extractor();

        assertThrows(IllegalArgumentException.class, () -> extractor.extractDelimiter(input));
    }


    @ParameterizedTest
    @ValueSource(strings = {"//--\\n1", "//11\\n1", "//+=\\n"})
    void 커스텀_구분자의_길이는_1이다(String input) throws Exception {
        Extractor extractor = new Extractor();

        assertThrows(IllegalArgumentException.class, () -> extractor.extractDelimiter(input));
    }

    @ParameterizedTest
    @ValueSource(strings = {"//1\\n1", "//a\\n1", "//균\\n1"})
    void 커스텀_구분자는_숫자나_영문_한글이_될_수_없다(String input) throws Exception {
        Extractor extractor = new Extractor();

        assertThrows(IllegalArgumentException.class, () -> extractor.extractDelimiter(input));
    }

    @Test
    void 숫자를_추출한다() throws Exception {
        //given

        //when

        //then
    }
}