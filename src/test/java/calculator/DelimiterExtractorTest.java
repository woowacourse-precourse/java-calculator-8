package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

import calculator.delimiter.Delimiter;
import calculator.delimiter.DelimiterExtractor;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimiterExtractorTest {

    @DisplayName("커스텀 구분자가 존재한다면 Optional에 담아 반환한다.")
    @Test
    void extract_if_custom_delimiter_exists() {
        // given
        final DelimiterExtractor delimiterExtractor = new DelimiterExtractor();
        final String input = "//;\\n1;2;3";

        // when
        final Optional<Delimiter> actual = delimiterExtractor.extract(input);

        // then
        assertAll(
                () -> assertThat(actual).isPresent(),
                () -> assertThat(actual.get()).isEqualTo(new Delimiter(";"))
        );
    }

    @DisplayName("커스텀 구분자가 존재하지 않는다면 빈 Optional을 반환한다.")
    @Test
    void extract_if_custom_delimiter_not_exists() {
        // given
        final DelimiterExtractor delimiterExtractor = new DelimiterExtractor();
        final String input = "1;2;3";

        // when
        final Optional<Delimiter> actual = delimiterExtractor.extract(input);

        // then
        assertThat(actual).isEmpty();
    }
}
