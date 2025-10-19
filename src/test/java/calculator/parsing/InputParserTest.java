package calculator.parsing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.validation.NumberParser;
import calculator.validation.NumberValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputParserTest {

    private NumberValidator numberValidator;
    private NumberParser numberParser;

    @BeforeEach
    void setup() {
        numberValidator = new NumberValidator();
        numberParser = new NumberParser(numberValidator);
    }

    @Test
    @DisplayName("빈 문자열을 입력하면 0을 반환한다")
    void 빈_문자열_테스트() {
        ParseContext context = new ParseContext(new InputRecord(""));
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("null을 입력하면 0을 반환한다")
    void null_입력_테스트() {
        ParseContext context = new ParseContext(new InputRecord(null));
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("숫자 하나를 입력하면 해당 숫자를 반환한다")
    void 단일_숫자_테스트() {
        ParseContext context = new ParseContext(new InputRecord("1"));
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(1);
    }

    @Test
    @DisplayName("쉼표로 구분된 숫자들의 합을 계산한다")
    void 쉼표_구분자_테스트() {
        ParseContext context = new ParseContext(new InputRecord("1,2,3"));
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("콜론으로 구분된 숫자들의 합을 계산한다")
    void 콜론_구분자_테스트() {
        ParseContext context = new ParseContext(new InputRecord("1:2:3"));
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("쉼표와 콜론을 혼합한 구분자로 숫자들의 합을 계산한다")
    void 혼합_구분자_테스트() {
        ParseContext context = new ParseContext(new InputRecord("1,2:3"));
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("커스텀 구분자로 숫자들의 합을 계산한다")
    void 커스텀_구분자_테스트() {
        ParseContext context = new ParseContext(
                new InputRecord("1;2;3"),
                new RegexRecord(";")
        );
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("공백이 포함된 입력을 처리한다")
    void 공백_포함_테스트() {
        ParseContext context = new ParseContext(new InputRecord(" 1 , 2 , 3 "));
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("큰 숫자들의 합을 계산한다")
    void 큰_숫자_테스트() {
        ParseContext context = new ParseContext(new InputRecord("100,200,300"));
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(600);
    }

    @Test
    @DisplayName("음수가 포함된 경우 예외를 발생시킨다")
    void 음수_예외_테스트() {
        ParseContext context = new ParseContext(new InputRecord("-1,2,3"));
        InputParser parser = new InputParser(context, numberParser);

        assertThatThrownBy(parser::parseAndCompute)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 입력할 수 없습니다");
    }

    @Test
    @DisplayName("유효하지 않은 문자가 포함된 경우 예외를 발생시킨다")
    void 유효하지_않은_문자_예외_테스트() {
        ParseContext context = new ParseContext(new InputRecord("1,a,3"));
        InputParser parser = new InputParser(context, numberParser);

        assertThatThrownBy(parser::parseAndCompute)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("유효하지 않은 숫자입니다");
    }

    @Test
    @DisplayName("연속된 구분자를 처리한다")
    void 연속_구분자_테스트() {
        ParseContext context = new ParseContext(new InputRecord("1,,2"));
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(3);
    }

    @Test
    @DisplayName("연산자 없이 기본 덧셈을 수행한다")
    void 기본_덧셈_연산자_테스트() {
        ParseContext context = new ParseContext(new InputRecord("1,2,3"));
        InputParser parser = new InputParser(context, numberParser);

        int result = parser.parseAndCompute();

        assertThat(result).isEqualTo(6);
    }
}
