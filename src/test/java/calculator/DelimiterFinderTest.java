package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class DelimiterFinderTest {
    private DelimiterFinder delimiterFinder = new DelimiterFinder();
    @Test
    @DisplayName("구분자가 ,와 :로 이루어져있을 때 구분자로 ,를 반환한다")
    void return_comma(){
        //given
        String delimiter = "1,2:3,4";

        //when
        String result = delimiterFinder.getDelimiter(delimiter);

        //then
        assertThat(result).isEqualTo(",");
    }

    @Test
    @DisplayName("커스텀 구분자로 ^가 입력되었을 때, 구분자로 ^를 반환한다")
    void return_single_custom_delimiter(){
        //given
        String delimiter = "//^\\n1^2^3";

        //when
        String result = delimiterFinder.getDelimiter(delimiter);

        //then
        assertThat(result).isEqualTo("^");
    }

    @Test
    @DisplayName("커스텀 구분자로 ^&*가 입력되었을 때, 구분자로 ^&*를 반환한다")
    void return_multi_custom_delimiter(){
        //given
        String delimiter = "//^&*\\n1^&*2^&*3";

        //when
        String result = delimiterFinder.getDelimiter(delimiter);

        //then
        assertThat(result).isEqualTo("^&*");
    }

    @Test
    @DisplayName("구분자가 없고 정수만 입력되었을 때, 구분자로 빈 문자열을 반환한다")
    void return_empty_string(){
        //given
        String delimiter = "12345";

        //when
        String result = delimiterFinder.getDelimiter(delimiter);

        //then
        assertThat(result).isEqualTo("");
    }

    @Test
    @DisplayName("커스텀 구분자를 지정하지 않았는데 ,나 : 외의 구분자가 입력되었다면 예외를 던진다")
    void have_to_set_custom_delimiter(){
        //given
        String delimiter = "1,2^3:4";

        //when & then
        assertThatThrownBy(() -> delimiterFinder.getDelimiter(delimiter))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("유효하지 않은 입력입니다.");

    }

    @Test
    @DisplayName("중간에 정수가 아닌 값이 포함되어 있다면 예외를 던진다")
    void is_not_integer(){
        //given
        String delimiter = "1,24a";

        //when & then
        assertThatThrownBy(() -> delimiterFinder.getDelimiter(delimiter))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("유효하지 않은 입력입니다.");

    }

    @Test
    @DisplayName("처음부터 문자가 입력되면 예외를 던진다")
    void is_not_integer_2(){
        //given
        String delimiter = "abcd,efgh";

        //when & then
        assertThatThrownBy(() -> delimiterFinder.getDelimiter(delimiter))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("유효하지 않은 입력입니다.");

    }

    @Test
    @DisplayName("커스텀 문자를 지정한 후 '\n'가 발견되지 않으면 예외를 던진다")
    void fail_without_new_line(){
        //given
        String delimiter = "//^^^^123";

        //when & then
        assertThatThrownBy(() -> delimiterFinder.getDelimiter(delimiter))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("유효하지 않은 입력입니다.");

    }

    @Test
    @DisplayName("구분자 ,와 :가 연속되는 경우 예외를 던진다")
    void is_consecutive_delimiters_1(){
        //given
        String delimiter = "1,2:,::3,4";

        //when & then
        assertThatThrownBy(() -> delimiterFinder.getDelimiter(delimiter))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("유효하지 않은 입력입니다.");

    }

    @Test
    @DisplayName("구분자 ,가 연속되는 경우 예외를 던진다")
    void is_consecutive_delimiters_2(){
        //given
        String delimiter = "1,2,,3,4";

        //when & then
        assertThatThrownBy(() -> delimiterFinder.getDelimiter(delimiter))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("유효하지 않은 입력입니다.");

    }

    @Test
    @DisplayName("구분자 :가 연속되는 경우 예외를 던진다")
    void is_consecutive_delimiters_3(){
        //given
        String delimiter = "1,2::3,4";

        //when & then
        assertThatThrownBy(() -> delimiterFinder.getDelimiter(delimiter))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("유효하지 않은 입력입니다.");

    }

}