package calculator.domain;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class NumberParserTest {
    private final NumberParser parser = new NumberParser();

    @Test
    void 빈문자열은0반환() {
        List<Integer> result = parser.parse("");
        assertThat(result).containsExactly(0);
    }

    @Test
    void 숫자만입력() {
        List<Integer> result = parser.parse("1");
        assertThat(result).containsExactly(1);
    }

//    테스트 값 예시, "1,2" / "1,2,3" / "1,2:3"
    @Test
    void 기본구분자문자열() {
        List<Integer> result = parser.parse("1,2:3");
        assertThat(result).containsExactly(1,2,3);
    }
    
    @Test
    void 커스텀구분자문자열() {
        List<Integer> result = parser.parse("//;\n1;2;3");
        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    void 커스텀구분자숫자만입력() {
        List<Integer> result = parser.parse("//;\n1");
        assertThat(result).containsExactly(1);
    }

    @Test
    void 연속된구분자는0으로판단() {
        List<Integer> result = parser.parse("1,,2");
        assertThat(result).containsExactly(1, 0, 2);
    }

    @Test
    void 마지막에빈토큰이존재() {
        List<Integer> result = parser.parse("//;\n1;2;3;");
        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    void 커스텀_구분자_여는_대괄호_사용() {
        List<Integer> result = parser.parse("//[\n1[2[3");
        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    void 커스텀구분자_기본구분자혼용() {
        List<Integer> result = parser.parse("//[\n1,2:3[4");
        assertThat(result).containsExactly(1, 2, 3, 4);
    }

//    음수는 -로 표현해야하는데 이미 구분자 외에 다른 문자가 포함되면 오류가 발생
//    음수 자체가 안나옴
//    @Test
//    void 잘못된형식의문자열_음수가포함() {
//        assertThatThrownBy(() -> parser.parse("1,-2,3"))
//                .isInstanceOf(IllegalArgumentException.class)
//                .hasMessageContaining("음수가 포함됨");
//    }

    // 잘못된 형식 (숫자 or // 로 시작 안 함)
    @Test
    void 잘못된형식의문자열_시작문자() {
        assertThatThrownBy(() -> parser.parse("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 또는 // 로 시작");
    }

    // 기본 구분자 외 문자 포함 시 예외
    @Test
    void 잘못된형식의문자열_기본구문자외문자포함() {
        assertThatThrownBy(() -> parser.parse("1,-2:3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("기본 구분자");
    }

    // 커스텀 구분자 외 문자 포함 시 예외
    @Test
    void 잘못된형식의문자열_커스텀구분자외문자포함() {
        assertThatThrownBy(() -> parser.parse("//;\n1;-2;3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("커스텀 구분자 외의 문자가 포함됨");
    }

}

