package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringSplitterTest {

    @DisplayName("여러 구분자를 통해 문자열을 구분한다.")
    @Test
    void split() {
        // given
        final StringSplitter stringSplitter = new StringSplitter();
        final String text = "1,2:3#16";
        final List<String> delimiters = List.of(",", ":", "#");

        // when
        final List<String> actual = stringSplitter.split(text, delimiters);

        // then
        assertThat(actual).containsExactlyInAnyOrder("1", "2", "3", "16");
    }
}
