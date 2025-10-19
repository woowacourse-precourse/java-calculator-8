package calculator.parser;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.*;

class StringSplitterTest {

    @Test
    void 빈_문자열은_빈_배열로_처리한다() {
        String input = "";
        Set<String> delimiters = Set.of(",", ":");

        String[] result = StringSplitter.split(input, delimiters);

        assertThat(result).isEmpty();
    }

    @Test
    void 쉼표와_콜론으로_분리한다() {
        String input = "1,2:3";
        Set<String> delimiters = Set.of(",", ":");

        String[] result = StringSplitter.split(input, delimiters);

        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 커스텀_구분자로_분리한다() {
        String input = "1;2;3";
        Set<String> delimiters = Set.of(",", ":", ";");

        String[] result = StringSplitter.split(input, delimiters);

        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 공백문자만_있는_입력은_빈_배열로_처리한다() {
        String input = "   ";
        Set<String> delimiters = Set.of(",", ":");

        String[] result = StringSplitter.split(input, delimiters);
        assertThat(result).isEmpty();
    }

    @Test
    void 연속된_구분자는_예외를_던진다() {
        String input = "1,,2";
        Set<String> delimiters = Set.of(",", ":");

        assertThatThrownBy(() -> StringSplitter.split(input, delimiters))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("잘못된 구분자 사용");
    }

    @Test
    void 구분자로_끝나면_예외를_던진다() {
        String input = "1,2,";
        Set<String> delimiters = Set.of(",", ":");

        assertThatThrownBy(() -> StringSplitter.split(input, delimiters))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("잘못된 구분자 사용");
    }

    @Test
    void 등록된_커스텀_구분자는_예외를_던지지_않는다() {
        String input = "1;2;3";
        Set<String> delimiters = Set.of(",", ":", ";");

        assertThatCode(() -> StringSplitter.split(input, delimiters))
                .doesNotThrowAnyException();
    }

    @Test
    void 다중문자_커스텀_구분자도_정상적으로_작동한다() {
        String input = "1--2--3";
        Set<String> delimiters = Set.of(",", ":", "--");

        String[] result = StringSplitter.split(input, delimiters);

        assertThat(result).containsExactly("1", "2", "3");
    }

    // 💡 추가: 숫자 형식 관련 입력은 Splitter가 검사하지 않는다.
    @Test
    void 숫자가_아니거나_음수가_포함되어도_예외를_던지지_않는다() {
        // 실제 검증은 PositiveNumber가 처리하므로 Splitter에서는 통과해야 함
        String input = "1,-1,a,2";
        Set<String> delimiters = Set.of(",", ":");

        assertThatCode(() -> StringSplitter.split(input, delimiters))
                .doesNotThrowAnyException();
    }
}
