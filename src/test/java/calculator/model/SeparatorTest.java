package calculator.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class SeparatorTest
{
    private Separator separator;

    @BeforeEach
    void setUp() {
        separator = new Separator();
    }

    @Nested
    @DisplayName("커스텀 구분자 여부 확인")
    class 커스텀_구분자_여부_확인
    {
        @Test
        @DisplayName("커스텀 구분자 있음")
        void 커스텀_구분자_있음()
        {
            String input = "//;\\n1;2;3";

            boolean result = separator.hasCustomSeparator(input);
            assertThat(result).isEqualTo(true);
        }

        @Test
        @DisplayName("커스텀 구분자 있음")
        void 커스텀_구분자_없음()
        {
            String input = "1,2:3";

            boolean result = separator.hasCustomSeparator(input);
            assertThat(result).isEqualTo(false);
        }
    }

    @Nested
    @DisplayName("구분자 갱신")
    class 구분자_갱신
    {
        @Test
        @DisplayName("커스텀 구분자 추가")
        void 커스텀_구분자_추가()
        {
            String input = "//;\\n1;2;3";
            String separators = ",|:";

            String[] result = separator.returnCustomSeparator(input, separators);

            assertThat(result[1]).isEqualTo(",|:|;");
        }
    }

    @Nested
    @DisplayName("구분자 갱신")
    class 구분자_기준_분리
    {
        @Test
        @DisplayName("분리")
        void 분리()
        {
            String input = "1,2:3";
            String separators = ",|:";

            String[] expected = new String[3];

            expected[0] = "1";
            expected[1] = "2";
            expected[2] = "3";


            String[] result = separator.doSeparator(input, separators);

            assertThat(result).isEqualTo(expected);
        }
    }

    @Nested
    @DisplayName("합산")
    class 합산
    {
        @Test
        @DisplayName("합산")
        void 합산()
        {
            String[] input = new String[3];

            input[0] = "1";
            input[1] = "2";
            input[2] = "3";

            int expected = 6;

            int result = separator.sumString(input);

            assertThat(result).isEqualTo(expected);
        }
    }

    @Nested
    @DisplayName("통합 테스트")
    class 통합_테스트
    {
        @Test
        @DisplayName("기본 구분자만")
        void 기본_구분자만()
        {
            String input = "1,2:3";

            int expected = 6;

            int result = separator.sumInput(input);

            assertThat(result).isEqualTo(expected);
        }

        @Test
        @DisplayName("커스텀 구분자")
        void 커스텀_구분자()
        {
            String input = "//;\\n1;2:3";

            int expected = 6;

            int result = separator.sumInput(input);

            assertThat(result).isEqualTo(expected);
        }
    }
}
