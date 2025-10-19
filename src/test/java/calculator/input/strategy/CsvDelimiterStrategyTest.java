package calculator.input.strategy;

import calculator.parsing.ParseContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CsvDelimiterStrategyTest {

    private CsvDelimiterStrategy strategy;

    @BeforeEach
    void setup() {
        strategy = new CsvDelimiterStrategy();
    }

    @Test
    @DisplayName("CSV 파일 경로를 커스텀 구분자로 감지한다")
    void CSV_파일_감지_테스트() {
        String input = "numbers.csv";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("CSV 확장자가 아닌 파일은 감지하지 않는다")
    void 비CSV_파일_감지_테스트() {
        String input = "data.txt";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("공백이 포함된 CSV 파일 경로를 감지한다")
    void 공백_포함_CSV_감지_테스트() {
        String input = "  numbers.csv  ";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("일반 숫자 문자열은 CSV로 감지하지 않는다")
    void 일반_문자열_감지_테스트() {
        String input = "1,2,3";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("리소스 폴더의 CSV 파일을 읽어서 파싱한다")
    void 리소스_CSV_파싱_테스트() {
        String input = "numbers.csv";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1,2,3,4");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q,\\E");
    }

    @Test
    @DisplayName("존재하지 않는 CSV 파일을 읽으면 예외를 발생시킨다")
    void 존재하지_않는_파일_예외_테스트() {
        String input = "nonexistent.csv";

        assertThatThrownBy(() -> strategy.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("파일을 읽을 수 없습니다");
    }

    @Test
    @DisplayName("CSV 파일 내용에서 공백을 제거한다")
    void 공백_제거_테스트() {
        String input = "numbers.csv";

        ParseContext result = strategy.parse(input);

        // numbers.csv의 내용이 "1,2,3,4"이므로 공백 제거 후에도 동일
        assertThat(result.inputRecord().raw()).doesNotContain(" ");
        assertThat(result.inputRecord().raw()).doesNotContain("\n");
    }

    @Test
    @DisplayName("CSV 파일은 쉼표 구분자를 사용한다")
    void 쉼표_구분자_테스트() {
        String input = "numbers.csv";

        ParseContext result = strategy.parse(input);

        assertThat(result.regexRecord().regex()).isEqualTo("\\Q,\\E");
    }

    @Test
    @DisplayName("소문자 csv 확장자를 감지한다")
    void 소문자_CSV_감지_테스트() {
        assertThat(strategy.hasCustomDelimiter("file.csv")).isTrue();
    }

    @Test
    @DisplayName("경로가 포함된 CSV 파일 이름을 감지한다")
    void 경로_포함_CSV_감지_테스트() {
        String input = "data/numbers.csv";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("CSV가 파일 이름 중간에 있으면 감지하지 않는다")
    void CSV_중간_포함_테스트() {
        String input = "csv_file.txt";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }
}
