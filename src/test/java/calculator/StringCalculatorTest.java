package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.LinkedHashMap;
import java.util.Map;

class StringCalculatorTest {

    @Test
    @DisplayName("빈 문자열 처리: 입력이 길이 0이면 합계 0을 반환.")
    void emptyStringReturnsZero() {
        // given
        String input = "";

        // when
        int result = StringCalculator.sum(input);

        // then
        assertThat(result).isEqualTo(0);
    }
    @Test
    @DisplayName("공백-only 예외: 입력이 공백 문자만으로 이루어져 있으면 예외를 던짐.")
    void whitespaceStringReturnsThrow() {
        // given
        String[] inputs = new String[]{" ", "\t", "\n"};

        for (String in : inputs) {
            // when & then
            assertThatThrownBy(() -> StringCalculator.sum(in))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
    @Test
    @DisplayName("기본 구분자(, :)로 토큰 분리 후 합산.")
    void sumWithDelimiters() {

        // given
        Map<String, Integer> inputs = new LinkedHashMap<>();
        inputs.put("1,2",    3);
        inputs.put("1:2:3",  6);
        inputs.put("1,2:3",  6);

        inputs.forEach((key, vel) ->
                assertThat(StringCalculator.sum(key)).isEqualTo(vel)
        );
    }
    @Test
    @DisplayName("커스텀 구분자 형식 검증: (\\)헤더가 존재하면 반드시 문자 1개 + \n 만족.")
    void supportsCustomHeader() {


    }
    @Test
    @DisplayName("통합 구분자 정규식: 기본 구분자에 커스텀 1문자 추가 및 이스케이프 처리.")
    void supportsMixedDelimiters() {
//통합 구분자 정규식: 기본[,:] + 커스텀(특수문자 이스케이프)

    }
    @Test
    @DisplayName("본문 분리: 본문 문자열을 통합 구분자 패턴으로 split.")
    void splitsTokensWithMixedDelimiters() {


    }
}
