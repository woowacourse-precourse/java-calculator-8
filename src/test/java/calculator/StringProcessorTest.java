package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class StringProcessorTest {
    private final long maxInt = Integer.MAX_VALUE;

    private final Validator validatorTest = new Validator();
    private final Calculator calculatorTest = new Calculator();
    private final StringProcessor stringProcessorTest = new StringProcessor(validatorTest, calculatorTest);

    @Test
    void null_입력에_대해서_오류를_발생한다() {
        assertThatThrownBy(() -> {
            stringProcessorTest.process(null);
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 빈_문자열_입력에_대해서_0을_리턴한다() {
        int result = stringProcessorTest.process("");
        int expected = 0;

        assertThat(result).isEqualTo(expected);
    }

    @DisplayName("커스텀 구분자를 지정했을 때")
    @Test
    void 커스텀_구분자_기준으로_문자열_구별하기() {
        int result = stringProcessorTest.process("//;\\n1,2:3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_구분자로_숫자를_지정() {
        assertThatThrownBy(() -> {
            stringProcessorTest.process("//4\\n1,2,345");
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 커스텀_구분자로_기본구분자_지정() {
        assertThatThrownBy(() -> {
            stringProcessorTest.process("//,\\n1,2,3");
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 커스텀_구분자로_여러자리_입력() {
        assertThatThrownBy(() -> {
            stringProcessorTest.process("//!!\\n1,2!3");
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 커스텀_구분자로_빈칸_입력() {
        assertThatThrownBy(() -> {
            stringProcessorTest.process("//\\n1,23");
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 커스텀_구분자로_공백_입력() {
        assertThatThrownBy(() -> {
            stringProcessorTest.process("// \\n1 2 3");
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 커스텀_구분자로_정규식_문자_입력() {
        int result = stringProcessorTest.process("//[\\n1[2,3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_구분자로_정규식_문자_입력2() {
        int result = stringProcessorTest.process("//]\\n1:2]3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_구분자로_정규식_문자_입력3() {
        int result = stringProcessorTest.process("//\\\\n1\\2,3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_구분자로_정규식_문자_입력4() {
        int result = stringProcessorTest.process("//$\\n1$2,3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_구분자로_정규식_문자_입력5() {
        int result = stringProcessorTest.process("//*\\n1*2,3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_구분자로_정규식_문자_입력6() {
        int result = stringProcessorTest.process("//+\\n1+2,3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_구분자로_정규식_문자_입력7() {
        int result = stringProcessorTest.process("//{\\n1{2,3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_구분자로_정규식_문자_입력8() {
        int result = stringProcessorTest.process("//}\\n1}2,3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_구분자로_정규식_문자_입력9() {
        int result = stringProcessorTest.process("//^\\n1^2,3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_구분자로_정규식_문자_입력10() {
        int result = stringProcessorTest.process("//-\\n1-2,3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 커스텀_지정자_문자열_사이에_공백_입력() {
        int result = stringProcessorTest.process("//-\\n 1-2,3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @DisplayName("커스텀 구분자가 없는 기본 형태")
    @Test
    void 기본구분자_입력() {
        int result = stringProcessorTest.process("1,2:3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 음수_입력에_대해서_예외_발생() {
        assertThatThrownBy(() -> {
            stringProcessorTest.process("1,-2:3");
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력0에_대해서_예외_발생() {
        assertThatThrownBy(() -> {
            stringProcessorTest.process("0,2:3");
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 연속된_구분자_입력() {
        int result = stringProcessorTest.process("1,,,:2:::3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 문자_입력() {
        assertThatThrownBy(() -> {
            stringProcessorTest.process("1,ㅁ,,:2:::3");
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 공백_입력() {
        int result = stringProcessorTest.process("");
        int expected = 0;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 띄어쓰기_입력() {
        int result = stringProcessorTest.process(" ");
        int expected = 0;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 숫자문자열_사이에_공백_입력() {
        int result = stringProcessorTest.process(" 1 , 2 : 3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 숫자의_합이_int_최대범위를_넘어설때() {
        assertThatThrownBy(() -> {
            stringProcessorTest.process("1," + maxInt);
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 단일숫자_입력이_int_최대범위를_넘어섬() {
        assertThatThrownBy(() -> {
            long supermax = maxInt + 1;
            stringProcessorTest.process(supermax + "");
        }).isInstanceOf(IllegalArgumentException.class);
    }
}
