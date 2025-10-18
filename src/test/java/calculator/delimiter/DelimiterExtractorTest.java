package calculator.delimiter;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class DelimiterExtractorTest {

    @ParameterizedTest
    @ValueSource(strings = {"1,2:3", " ", "1,2", ""})
    void 커스텀_구분자_문법이_없으면_빈_문자열을_반환한다(String input) {
        // Act
        String delimiter = DelimiterExtractor.extract(input);

        // Assert
        assertThat(delimiter).isEqualTo("");
    }
}
