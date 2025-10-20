package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;
import org.junit.jupiter.api.Test;

class DelimiterExtractorTest {

    @Test
    void 입력의_길이가_5보다_작은_경우_빈값을_반환한다() {
        DelimiterExtractor delimiterExtractor = new DelimiterExtractor();
        assertEquals(Optional.empty(), delimiterExtractor.extract("12:5"));
    }

    @Test
    void 커스텀구분자의_접두사가_올바르지_않으면_빈값을_반환한다() {
        DelimiterExtractor delimiterExtractor = new DelimiterExtractor();
        assertEquals(Optional.empty(), delimiterExtractor.extract("!!a\\n5a2"));
    }

    @Test
    void 커스텀구분자의_접미사가_올바르지_않으면_빈값을_반환한다() {
        DelimiterExtractor delimiterExtractor = new DelimiterExtractor();
        assertEquals(Optional.empty(), delimiterExtractor.extract("//@\\a12@5"));
    }

    @Test
    void 커스텀구분자의_길이가_2이상이면_빈값을_반환한다() {
        DelimiterExtractor delimiterExtractor = new DelimiterExtractor();
        assertEquals(Optional.empty(), delimiterExtractor.extract("//@@\\n1@@2"));
    }

    @Test
    void 커스텀구분자가_숫자면_빈값을_반환한다() {
        DelimiterExtractor delimiterExtractor = new DelimiterExtractor();
        assertEquals(Optional.empty(), delimiterExtractor.extract("//2\\33211"));
    }

    @Test
    void 올바른_커스텀구분자_입력이_주어지면_커스텀구분자를_반환한다() {
        DelimiterExtractor delimiterExtractor = new DelimiterExtractor();
        assertEquals(Optional.of(','), delimiterExtractor.extract("//,\\n1,2"));
    }
}