package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class NumberSeparatorTest {
    private final NumberSeparator numberSeparator = new NumberSeparator();

    @Test
    @DisplayName("커스텀 구분자를 기준으로 문자열을 분리한다 1")
    void separate_by_custom_delimiter_1(){
        //given
        String delimiter = ",,";
        String input = "//,,\\n11,,22,,";

        //when
        int[] result = numberSeparator.separateStringIntoNumberByDelimiter(delimiter, input);
        int[] expected = {11, 22};

        //then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    @DisplayName("커스텀 구분자를 기준으로 문자열을 분리한다 2")
    void separate_by_custom_delimiter_2(){
        //given
        String delimiter = "^%";
        String input = "//^%\\n11^%22^%";

        //when
        int[] result = numberSeparator.separateStringIntoNumberByDelimiter(delimiter, input);
        int[] expected = {11, 22};

        //then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    @DisplayName(",를 기준으로 문자열을 분리한다")
    void separate_by_comma(){
        //given
        String delimiter = ",";
        String input = "11,22,";

        //when
        int[] result = numberSeparator.separateStringIntoNumberByDelimiter(delimiter, input);
        int[] expected = {11, 22};

        //then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    @DisplayName(":를 기준으로 문자열을 분리한다")
    void separate_by_cologne(){
        //given
        String delimiter = ":";
        String input = "11:22:";

        //when
        int[] result = numberSeparator.separateStringIntoNumberByDelimiter(delimiter, input);
        int[] expected = {11, 22};

        //then
        assertThat(result).isEqualTo(expected);
    }
}