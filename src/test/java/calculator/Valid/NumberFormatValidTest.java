package calculator.Valid;

import static org.assertj.core.api.Assertions.*;

import calculator.domain.CustomDelimiter;
import calculator.domain.Delimiter;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumberFormatValidTest {

    private final NumberFormatValid numberFormatValid = new NumberFormatValid();

    @Test
    @DisplayName("기본 커스텀 구분자 사용")
    void default_delimiter_Success(){

        // given
        Set<Delimiter> delimiters = new HashSet<>();
        delimiters.add(new CustomDelimiter("*"));
        delimiters.add(new CustomDelimiter(","));
        String testStr = "0.5,2";

        // when - then
        assertThatThrownBy(() -> numberFormatValid.customDelimiterCheck(delimiters, testStr))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("지정한 커스텀 구분자 사용")
    void custom_delimiter_Success(){

        // given
        Set<Delimiter> delimiters = new HashSet<>();
        delimiters.add(new CustomDelimiter("="));
        delimiters.add(new CustomDelimiter("-"));
        String testStr = "1=5-2";

        // when - then
        assertThat(numberFormatValid.customDelimiterCheck(delimiters, testStr)).isTrue();
    }


    @Test
    @DisplayName("지정되지 않은 커스텀 구분자 사용")
    void no_custom_delimiter_Ex(){

        // given
        Set<Delimiter> delimiters = new HashSet<>();
        delimiters.add(new CustomDelimiter("#"));
        delimiters.add(new CustomDelimiter("&"));
        String testStr = "4=5-2";

        // when - then
        assertThatThrownBy(() -> numberFormatValid.customDelimiterCheck(delimiters, testStr))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자와 구분자가 연속으로 붙어 있는경우 문자 허용")
    void delimiter_split_gap(){

        // given
        Set<Delimiter> delimiters = new HashSet<>();
        delimiters.add(new CustomDelimiter("*"));
        delimiters.add(new CustomDelimiter(","));
        String testStr = "1.5,,2";

        // when - then

    }
}