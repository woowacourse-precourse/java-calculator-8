package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumberExtractorTest {

    @Test
    @DisplayName("쉼표와 콜론으로 구분된 숫자를 추출한다")
    void splitByDefaultDelimiters() {
        NumberExtractor extractor = new NumberExtractor();
        List<Integer> result = extractor.splitToNumbers("1,2:3", Arrays.asList(",", ":"));

        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    @DisplayName("연속 구분자는 예외를 발생시킨다")
    void consecutiveDelimitersThrowsException() {
        NumberExtractor extractor = new NumberExtractor();
        assertThatThrownBy(() ->
                extractor.splitToNumbers("1,,2", Arrays.asList(",", ":"))
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("공백이 포함된 입력은 예외를 발생시킨다")
    void spaceThrowsException() {
        NumberExtractor extractor = new NumberExtractor();
        assertThatThrownBy(() ->
                extractor.splitToNumbers("1, 2", Arrays.asList(",", ":"))
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시작과 끝 구분자는 허용된다")
    void startAndEndDelimiterAllowed() {
        NumberExtractor extractor = new NumberExtractor();
        List<Integer> result = extractor.splitToNumbers(",1,2,", Arrays.asList(",", ":"));

        assertThat(result).containsExactly(1, 2);
    }
}