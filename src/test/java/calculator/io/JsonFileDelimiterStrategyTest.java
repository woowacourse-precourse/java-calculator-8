package calculator.io;

import calculator.parsing.ParseContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class JsonFileDelimiterStrategyTest {

    private JsonFileDelimiterStrategy strategy;

    @BeforeEach
    void setup() {
        JsonDelimiterStrategy jsonDelimiterStrategy = new JsonDelimiterStrategy();
        strategy = new JsonFileDelimiterStrategy(jsonDelimiterStrategy);
    }

    @Test
    @DisplayName("JSON 파일 경로를 커스텀 구분자로 감지한다")
    void JSON_파일_감지_테스트() {
        String input = "data.json";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("JSON 확장자가 아닌 파일은 감지하지 않는다")
    void 비JSON_파일_감지_테스트() {
        String input = "data.csv";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("공백이 포함된 JSON 파일 경로를 감지한다")
    void 공백_포함_JSON_감지_테스트() {
        String input = "  data.json  ";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("일반 JSON 문자열은 파일로 감지하지 않는다")
    void 일반_JSON_문자열_감지_테스트() {
        String input = "{\"regex\":\",\",\"numbers\":\"1,2,3\"}";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("존재하지 않는 JSON 파일을 읽으면 예외를 발생시킨다")
    void 존재하지_않는_파일_예외_테스트() {
        String input = "nonexistent.json";

        assertThatThrownBy(() -> strategy.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("파일을 읽을 수 없습니다");
    }

    @Test
    @DisplayName("소문자 json 확장자를 감지한다")
    void 소문자_JSON_감지_테스트() {
        assertThat(strategy.hasCustomDelimiter("file.json")).isTrue();
    }

    @Test
    @DisplayName("경로가 포함된 JSON 파일 이름을 감지한다")
    void 경로_포함_JSON_감지_테스트() {
        String input = "data/config.json";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("JSON이 파일 이름 중간에 있으면 감지하지 않는다")
    void JSON_중간_포함_테스트() {
        String input = "json_file.txt";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("생성자로 주입된 JsonDelimiterStrategy를 사용한다")
    void 의존성_주입_테스트() {
        JsonDelimiterStrategy mockStrategy = new JsonDelimiterStrategy();
        JsonFileDelimiterStrategy fileStrategy = new JsonFileDelimiterStrategy(mockStrategy);

        assertThat(fileStrategy).isNotNull();
        assertThat(fileStrategy.hasCustomDelimiter("test.json")).isTrue();
    }

    @Test
    @DisplayName("빈 파일 이름은 JSON 파일로 감지하지 않는다")
    void 빈_파일_이름_테스트() {
        String input = "";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("확장자만 있는 입력을 감지한다")
    void 확장자만_있는_입력_테스트() {
        String input = ".json";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isTrue();
    }
}
