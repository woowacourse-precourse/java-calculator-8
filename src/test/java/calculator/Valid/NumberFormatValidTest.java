package calculator.Valid;

import static org.junit.jupiter.api.Assertions.*;

import calculator.domain.CustomDelimiter;
import calculator.domain.Delimiter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumberFormatValidTest {

    private final NumberFormatValid numberFormatValid = new NumberFormatValid();

    @Test
    @DisplayName("지정한 커스텀 구분자 사용")
    void custom_delimiter_Success(){

        // given
        Set<Delimiter> delimiters = new HashSet<>();
        delimiters.add(new CustomDelimiter("="));
        delimiters.add(new CustomDelimiter("-"));
        String testStr = "0=5-2";

        // when - then
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> numberFormatValid.noCustomDelimiterCheck(delimiters, testStr))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("지정되지 않은 커스텀 구분자 사용")
    void no_custom_delimiter_Ex(){

        // given
        Set<Delimiter> delimiters = new HashSet<>();
        delimiters.add(new CustomDelimiter("#"));
        delimiters.add(new CustomDelimiter("&"));
        String testStr = "0=5-2";

        // when - then
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> numberFormatValid.noCustomDelimiterCheck(delimiters, testStr))
                .isInstanceOf(IllegalArgumentException.class);
    }

}