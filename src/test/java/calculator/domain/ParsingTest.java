package calculator.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ParsingTest {
    @Test
    void 빈_문자얼_0으로_변환() {
        Parsing parser = new Parsing("");
        Numbers numbers = parser.parsingString();
        double sum = numbers.sum();
        assertThat(sum).isEqualTo(0);
    }

    @Test
    void 입력값이_null일때_0으로_변환() {
        Parsing parser = new Parsing(null);
        Numbers numbers = parser.parsingString();
        double sum = numbers.sum();
        assertThat(sum).isEqualTo(0);
    }

    @Test
    void 기본_구분자_파싱_정수() {
        Parsing pasrserComma = new Parsing("1,2");
        assertThat(pasrserComma.parsingString().sum()).isEqualTo(3);

        Parsing parserColon = new Parsing("1:2");
        assertThat(parserColon.parsingString().sum()).isEqualTo(3);

        Parsing parserBoth = new Parsing("1:2,3");
        assertThat(parserBoth.parsingString().sum()).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_파싱() {
        Parsing parser = new Parsing("//;\n1;2");
        assertThat(parser.parsingString().sum()).isEqualTo(3);
    }

    @Test
    void 모든_구분자_파싱() {
        Parsing parser = new Parsing("//;\n1;2,3:4");
        assertThat(parser.parsingString().sum()).isEqualTo(10);
    }

    @Test
    void 파싱_클래스_내_음수_허용_디폴트구분자() {
        Parsing parser = new Parsing("1:2,-3:4");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수 금지");
    }

    @Test
    void 파싱_클래스_내_음수_허용_커스텀구분자() {
        Parsing parser = new Parsing("//;\n1;2,3:4:-5");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수 금지");
    }

    @Test
    void 파싱_클래스_내_소수_허용_디폴트구분자() {
        Parsing parser = new Parsing("1,2,3:4:3.5");
        assertThat(parser.parsingString().sum()).isEqualTo(13.5);
    }

    @Test
    void 파싱_클래스_내_소수_허용_커스텀구분자() {
        Parsing parser = new Parsing("//;\n1;2,3:4:3.5");
        assertThat(parser.parsingString().sum()).isEqualTo(13.5);
    }


    @Test
    void 정의되지않은_구분자_예외처리() {
        Parsing parser = new Parsing("1[3");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수부호/소수점 사용 오류 or 구분자 정의 X");
    }

    @Test
    void 연속된_구분자_예외처리() {
        Parsing parser = new Parsing("1,,3");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자는 연속으로 불가");
    }

    @Test
    void 구분자_시그니처_비었을때_예외처리() {
        Parsing parser = new Parsing("//\n1");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자 시그니처 속 문자필요");
    }

    @Test
    void 구분자_2개이상_예외처리() {
        Parsing parser = new Parsing("//;;\n1");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자는 하나");
    }

    @Test
    void 구분자가_숫자일때_예외처리() {
        Parsing parser = new Parsing("//3\n1,3,3");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자는 문자만");
    }

    @Test
    void 구분자없는_음수부호_사용_예외처리() {
        Parsing parser = new Parsing("//;\n1,3;3-2:1");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수부호/소수점 사용 오류 or 구분자 정의 X");
    }

    @Test
    void 음수부호_연속사용_예외처리() {
        Parsing parser = new Parsing("//;\n1,3;3-2:1,--3");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수부호/소수점 사용 오류 or 구분자 정의 X");
    }

    @Test
    void 음수부호_단독사용_예외처리() {
        Parsing parser = new Parsing("//;\n1,3;3-2:1,--3,-");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수부호/소수점 사용 오류 or 구분자 정의 X");
    }

    @Test
    void 구분자없는_소수점부호_사용_예외처리() {
        Parsing parser = new Parsing("//;\n1,3;3-2:1.93.5");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수부호/소수점 사용 오류 or 구분자 정의 X");
    }

    @Test
    void 소수점부호_연속사용_예외처리() {
        Parsing parser = new Parsing("//;\n1,3;3-2:1,--3,9..9");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수부호/소수점 사용 오류 or 구분자 정의 X");
    }

    @Test
    void 소수점부호_단독사용_예외처리() {
        Parsing parser = new Parsing("//;\n1,3;3-2:1,--3,-,.");
        assertThatThrownBy(() -> parser.parsingString())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수부호/소수점 사용 오류 or 구분자 정의 X");
    }
}
