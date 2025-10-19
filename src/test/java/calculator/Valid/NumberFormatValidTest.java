package calculator.Valid;

import static org.assertj.core.api.Assertions.*;

import calculator.domain.CustomDelimiter;
import calculator.domain.Delimiter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumberFormatValidTest {

    private final NumberFormatValid numberFormatValid = new NumberFormatValid();

    @Test
    @DisplayName("기본 커스텀 구분자 사용 검증 성공")
    void default_delimiter_Success(){

        // given
        List<Delimiter> delimiters = new ArrayList<>();
        delimiters.add(new CustomDelimiter(":"));
        delimiters.add(new CustomDelimiter(","));
        String testStr = "1:5,2";

        // when - then
        assertThat(numberFormatValid.customDelimiterCheck(delimiters, testStr)).isTrue();
    }

    @Test
    @DisplayName("지정한 커스텀 구분자 사용 검증 성공")
    void custom_delimiter_Success(){

        // given
        List<Delimiter> delimiters = new ArrayList<>();
        delimiters.add(new CustomDelimiter("="));
        delimiters.add(new CustomDelimiter("-"));
        String testStr = "1=5-2";

        // when - then
        assertThat(numberFormatValid.customDelimiterCheck(delimiters, testStr)).isTrue();
    }

    @Test
    @DisplayName("지정되지 않은 커스텀 구분자 사용 예외 발생")
    void no_custom_delimiter_Ex(){

        // given
        List<Delimiter> delimiters = new ArrayList<>();
        delimiters.add(new CustomDelimiter("#"));
        delimiters.add(new CustomDelimiter("&"));
        String testStr = "4=5-2";

        // when - then
        assertThatThrownBy(() -> numberFormatValid.customDelimiterCheck(delimiters, testStr))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자 입력 부분에 음수가 있는 경우 예외 발생")
    void negative_number_Ex(){

        // given
        List<Delimiter> delimiters = new ArrayList<>();
        delimiters.add(new CustomDelimiter("!"));
        delimiters.add(new CustomDelimiter("@"));
        String testStr = "-4!-5@2";

        // when - then
        assertThatThrownBy(() -> numberFormatValid.customDelimiterCheck(delimiters, testStr))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자보다 구분자가 먼저 입력 되는 경우 경우 검증 성공")
    void first_appearance_delimiter_Success(){

        // given
        List<Delimiter> delimiters = new ArrayList<>();
        delimiters.add(new CustomDelimiter("*"));
        delimiters.add(new CustomDelimiter("+"));
        String testStr = "+5+4*3";

        // when - then
        assertThat(numberFormatValid.customDelimiterCheck(delimiters, testStr)).isTrue();
    }
}