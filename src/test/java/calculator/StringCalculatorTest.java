package calculator;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class StringCalculatorTest {

    StringCalculator calculator = new StringCalculator();

    /*calculator 통합 테스트*/
    @Test
    void 빈칸_입력일때_0_반환(){
        //given
        String input = "";
        //when
        int result = calculator.calculate(input);
        //then
        Assertions.assertThat(result).isEqualTo(0);
    }

    @Test
    void 공백_입력일때_0_반환(){
        //given
        String input = " ";
        //when
        int result = calculator.calculate(input);
        //then
        Assertions.assertThat(result).isEqualTo(0);
    }


    @Test
    void 정상값입력_테스트(){
        //given
        String input = "1,2,3";
        //when
        int result = calculator.calculate(input);
        //then
        Assertions.assertThat(result).isEqualTo(6);
    }

    @Test
    void 커스텀구분자_입력_테스트(){
        //given
        String input = "//;\\n1;2,3";
        //when
        int result = calculator.calculate(input);
        //then
        Assertions.assertThat(result).isEqualTo(6);
    }

    @Test
    void 구분자중복시_입력_테스트(){
        //given
        String input = "//:::\\n1:::2:3";
        //when
        int result = calculator.calculate(input);
        //then
        Assertions.assertThat(result).isEqualTo(6);
    }

    @Test
    void 구분자없을시_입력_테스트(){
        //given
        String input = "//\\n1:2:3";
        //when
        Assertions.assertThatThrownBy(() -> calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("커스텀 구분자가 비어있습니다.");
    }

    @Test
    void 잘못된_구분자_입력테스트(){
        //given
        String input = "1,2;3";
        //when&then
        Assertions.assertThatThrownBy(() -> calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자 형식이 잘못되었습니다.");
    }

    @Test
    void 음수값입력_테스트(){
        //given
        String input = "1,2:-3";
        //when&then
        Assertions.assertThatThrownBy(() -> calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수는 입력할 수 없습니다.");
    }



    /*calculator 서부함수 테스트*/

    @Test
    void addNumbers함수_더하기_테스트(){
        //given
        List<Integer> input = new ArrayList<>(List.of(1,2,3));
        //when
        int result = calculator.addNumbers(input);
        //then
        Assertions.assertThat(result).isEqualTo(6);
    }

    @Test
    void getSplitIntegerNumbers_정상변환_테스트(){
        //given
        List<String> input = new ArrayList<>(List.of("1","2","3"));
        List<Integer> expected = new ArrayList<>(List.of(1,2,3));
        //when
        List<Integer> result = calculator.getSplitIntegerNumbers(input);
        //then
        Assertions.assertThat(result).isEqualTo(expected);
    }

    @Test
    void getSplitIntegerNumbers_구분자포함_예외_테스트(){
        //given
        List<String> input = new ArrayList<>(List.of("1:","2","3"));
        //when&then
        Assertions.assertThatThrownBy(() -> calculator.getSplitIntegerNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자 형식이 잘못되었습니다.");
    }

    @Test
    void checkNegativeNumbers_음수체크_테스트(){
        //given
        List<Integer> input = new ArrayList<>(List.of(1,-2,3));
        //when&then
        Assertions.assertThatThrownBy(() -> calculator.checkNegativeNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수는 입력할 수 없습니다.");
    }

    @Test
    void getSplitNumbers_문자열_분리테스트(){
        //given
        List<String> input = new ArrayList<>(List.of("1::2:3"));
        String delimiter = "::";
        List<String> expected = new ArrayList<>(List.of("1","2:3"));
        //when
        List<String> result = calculator.getSplitNumbers(input, "::");
        //then
        Assertions.assertThat(result).isEqualTo(expected);
    }

    @Test
    void isCustomDelimiterFormat_구분자_있음(){
        //given
        String input = "//;\\n1:2:3";
        //when
        boolean result = calculator.isCustomDelimiterFormat(input);
        //then
        Assertions.assertThat(result).isEqualTo(true);
    }

    @Test
    void isCustomDelimiterFormat_구분자_없음(){
        //given
        String input = "1:2:3";
        //when
        boolean result = calculator.isCustomDelimiterFormat(input);
        //then
        Assertions.assertThat(result).isEqualTo(false);
    }

    @Test
    void isCustomDelimiterFormat_구분자_닫힘_없음(){
        //given
        String input = "//1:2:3";
        //when&then
        Assertions.assertThatThrownBy(() -> calculator.isCustomDelimiterFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자가 닫히지 않았습니다.");
    }

    @Test
    void getCustomDelimiter_구분자_추출(){
        //given
        String input = "//abc\\n1:2:3";
        //when
        String result = calculator.getCustomDelimiter(input);
        //then
        Assertions.assertThat(result).isEqualTo("abc");
    }

    @Test
    void changeInputStringList_구분자이후_문자열_추출(){
        //given
        String input = "//abc\\n1:2:3";
        //when
        String result = calculator.changeInputStringList(input);
        //then
        Assertions.assertThat(result).isEqualTo("1:2:3");
    }

}