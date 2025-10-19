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
        String test1 = "//;\\r";
        String test2 = "//;\\r5;4;6";

        // when - then
        Assertions.assertThatThrownBy(() -> valid.checkCustomDelimiterFormat(test1))
                .isInstanceOf(IllegalArgumentException.class);


        Assertions.assertThatThrownBy(() -> valid.checkCustomDelimiterFormat(test2))
                .isInstanceOf(IllegalArgumentException.class);

    }

    @Test
    @DisplayName("커스텀 구분자를 지정하는 방식이 정상이다.")
    void checkCustomDelimiterFormatSuccess() {
        // given
        String test1 = "//n\\\\\\n";
        String test2 = "//;\\n1";

        // when - then
        Assertions.assertThat(valid.checkCustomDelimiterFormat(test1)).isTrue();
        Assertions.assertThat(valid.checkCustomDelimiterFormat(test2)).isTrue();
    }

    @Test
    @DisplayName("커스텀 구분자에 숫자가 들어간 경우 예외 발생")
    void custom_delimiter_no_number() {
        // given
        String test1 = "//123\\n1,2,3";

        // when - then
        Assertions.assertThatThrownBy(() -> valid.checkCustomDelimiterFormat(test1))
                .isInstanceOf(IllegalArgumentException.class);
    }

}