package calculator.Valid;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimiterFormatValidTest {

    private final DelimiterFormatValid valid = new DelimiterFormatValid();

    @Test
    @DisplayName("커스텀 구분자를 지정하는 방식이 비정상이다.")
    void checkCustomDelimiterFormatEx() {
        // given
        String test1 = "/;\n";
        String test2 = "//;\r5;4;6";

        // when - then
        Assertions.assertThatThrownBy(() -> valid.checkCustomDelimiterFormat(test1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("커스텀 구분자를 지정하는 형식을 지켜주세요 (형식) // + 구분자 + \\n");

        Assertions.assertThatThrownBy(() -> valid.checkCustomDelimiterFormat(test2))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("커스텀 구분자를 지정하는 형식을 지켜주세요 (형식) // + 구분자 + \\n");
    }

    @Test
    @DisplayName("커스텀 구분자를 지정하는 방식이 정상이다.")
    void checkCustomDelimiterFormatSuccess() {
        // given
        String test1 = "//n\\\\\n";
        String test2 = "//;\\\\\n";

        // when - then
        Assertions.assertThat(valid.checkCustomDelimiterFormat(test1)).isTrue();
        Assertions.assertThat(valid.checkCustomDelimiterFormat(test2)).isTrue();
    }

}