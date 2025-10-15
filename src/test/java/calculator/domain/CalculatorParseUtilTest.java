package calculator.domain;

import static org.assertj.core.api.Assertions.*;

import calculator.util.CalculatorParseUtil;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorParseUtilTest {

    @Test
    @DisplayName("커스텀 구분자가 있는 경우 분리를 한다")
    void parse_Delimiter(){
        // given
        String delimiter = "//;tr \n";

        // when
        List<String> strings = CalculatorParseUtil.parseCustomDelimiter(delimiter);

        // then
        assertThat(strings).containsExactly(";", "t", "r", " ");
    }

    @Test
    @DisplayName("커스텀 구분자로 숫자를 분리 한다")
    void parse_Delimiter_Number(){

        // given
        List<Delimiter> delimiters = new ArrayList<>();
        String number = "0;5;8%5";
        delimiters.add(new CustomDelimiter(";"));
        delimiters.add(new CustomDelimiter("%"));

        // when
        List<Long> longs = CalculatorParseUtil.parseNumber(delimiters, number);

        // then
        assertThat(longs).containsExactly(0L, 5L, 8L, 5L);
    }

    @Test
    @DisplayName("커스텀 구분자에 이스케이프 문자가 필요한 문자 가 있어도 숫자를 분리 한다")
    void parse_escape_Delimiter_Number(){

        // given
        List<Delimiter> delimiters = new ArrayList<>();
        String number = "1!2@3#4$5%6";
        delimiters.add(new CustomDelimiter("!"));
        delimiters.add(new CustomDelimiter("@"));
        delimiters.add(new CustomDelimiter("#"));
        delimiters.add(new CustomDelimiter("$"));
        delimiters.add(new CustomDelimiter("%"));

        // when
        List<Long> longs = CalculatorParseUtil.parseNumber(delimiters, number);

        // then
        assertThat(longs).containsExactly( 1L, 2L, 3L, 4L, 5L, 6L);
    }

}