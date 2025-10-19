package calculator.io;

import calculator.parsing.InputMetadata;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MetadataExtractorTest {

    @Test
    @DisplayName("메타데이터가 없는 입력은 기본값을 반환한다")
    void 메타데이터_없음_기본값_테스트() {
        String input = "1,2,3";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("+");
        assertThat(metadata.format()).isEqualTo("default");
    }

    @Test
    @DisplayName("덧셈 연산자와 기본 포맷을 추출한다")
    void 덧셈_연산자_추출_테스트() {
        String input = "1,2,3;meta(op=+,format=default)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("+");
        assertThat(metadata.format()).isEqualTo("default");
    }

    @Test
    @DisplayName("곱셈 연산자를 추출한다")
    void 곱셈_연산자_추출_테스트() {
        String input = "2,3,4;meta(op=*)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("*");
        assertThat(metadata.format()).isEqualTo("default");
    }

    @Test
    @DisplayName("뺄셈 연산자를 추출한다")
    void 뺄셈_연산자_추출_테스트() {
        String input = "10,5,2;meta(op=-)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("-");
    }

    @Test
    @DisplayName("나눗셈 연산자를 추출한다")
    void 나눗셈_연산자_추출_테스트() {
        String input = "100,5,2;meta(op=/)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("/");
    }

    @Test
    @DisplayName("JSON 포맷을 추출한다")
    void JSON_포맷_추출_테스트() {
        String input = "1,2,3;meta(format=json)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("+");
        assertThat(metadata.format()).isEqualTo("json");
    }

    @Test
    @DisplayName("연산자와 포맷을 모두 추출한다")
    void 연산자_포맷_모두_추출_테스트() {
        String input = "1,2,3;meta(op=*,format=json)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("*");
        assertThat(metadata.format()).isEqualTo("json");
    }

    @Test
    @DisplayName("포맷이 먼저 오고 연산자가 나중에 와도 추출한다")
    void 순서_바뀐_메타데이터_추출_테스트() {
        String input = "1,2,3;meta(format=json,op=-)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("-");
        assertThat(metadata.format()).isEqualTo("json");
    }

    @Test
    @DisplayName("메타데이터를 입력에서 제거한다")
    void 메타데이터_제거_테스트() {
        String input = "1,2,3;meta(op=*,format=json)";

        String cleaned = MetadataExtractor.strip(input);

        assertThat(cleaned).isEqualTo("1,2,3");
        assertThat(cleaned).doesNotContain("meta");
    }

    @Test
    @DisplayName("메타데이터가 없는 입력은 그대로 반환한다")
    void 메타데이터_없음_제거_테스트() {
        String input = "1,2,3";

        String cleaned = MetadataExtractor.strip(input);

        assertThat(cleaned).isEqualTo("1,2,3");
    }

    @Test
    @DisplayName("공백이 포함된 메타데이터를 처리한다")
    void 공백_포함_메타데이터_테스트() {
        String input = "1,2,3 ;meta( op=* , format=json )";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("*");
        assertThat(metadata.format()).isEqualTo("json");
    }

    @Test
    @DisplayName("연산자만 있는 메타데이터를 처리한다")
    void 연산자만_있는_메타데이터_테스트() {
        String input = "1,2,3;meta(op=/)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("/");
        assertThat(metadata.format()).isEqualTo("default");
    }

    @Test
    @DisplayName("포맷만 있는 메타데이터를 처리한다")
    void 포맷만_있는_메타데이터_테스트() {
        String input = "1,2,3;meta(format=json)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("+");
        assertThat(metadata.format()).isEqualTo("json");
    }

    @Test
    @DisplayName("잘못된 형식의 메타데이터는 기본값을 반환한다")
    void 잘못된_메타데이터_형식_테스트() {
        String input = "1,2,3;meta(invalid)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("+");
        assertThat(metadata.format()).isEqualTo("default");
    }

    @Test
    @DisplayName("메타데이터 제거 후 공백을 정리한다")
    void 메타데이터_제거_후_공백_정리_테스트() {
        String input = "1,2,3  ;meta(op=*)";

        String cleaned = MetadataExtractor.strip(input);

        assertThat(cleaned).isEqualTo("1,2,3");
    }

    @Test
    @DisplayName("커스텀 구분자와 함께 메타데이터를 처리한다")
    void 커스텀_구분자_메타데이터_테스트() {
        String input = "//;\\n1;2;3;meta(op=*,format=json)";

        InputMetadata metadata = MetadataExtractor.extract(input);
        String cleaned = MetadataExtractor.strip(input);

        assertThat(metadata.operator()).isEqualTo("*");
        assertThat(metadata.format()).isEqualTo("json");
        assertThat(cleaned).isEqualTo("//;\\n1;2;3");
    }

    @Test
    @DisplayName("하이픈이 포함된 포맷을 처리한다")
    void 하이픈_포함_포맷_테스트() {
        String input = "1,2,3;meta(format=custom-format)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.format()).isEqualTo("custom-format");
    }

    @Test
    @DisplayName("언더스코어가 포함된 포맷을 처리한다")
    void 언더스코어_포함_포맷_테스트() {
        String input = "1,2,3;meta(format=custom_format)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.format()).isEqualTo("custom_format");
    }

    @Test
    @DisplayName("숫자가 포함된 포맷을 처리한다")
    void 숫자_포함_포맷_테스트() {
        String input = "1,2,3;meta(format=format123)";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.format()).isEqualTo("format123");
    }
}
