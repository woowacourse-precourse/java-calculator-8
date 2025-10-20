package calculator.util;

import calculator.domain.Delimiter;
import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.junit.jupiter.api.Assertions.*;

class DelimiterExtractorTest {
    @Test
    void 커스텀_구분자_추출_테스트() {
        assertSimpleTest(() -> {
            String input = "//1\n2;3;4";

            Delimiter extract = DelimiterExtractor.extract(input);
            assertEquals(Pattern.quote("1"), extract.delimiter());
        });
    }

}
