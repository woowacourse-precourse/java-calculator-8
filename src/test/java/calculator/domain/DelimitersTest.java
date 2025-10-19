package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class DelimitersTest {

    @Test
    void createFrom() {
        String userInput = "//a\n123";

        assertDoesNotThrow(() -> Delimiters.createFrom(userInput));
    }

//    @Test
//    void createFromFail() {
//        String userInput = "//asdf\n1";
//
//        assertThatThrownBy(() -> Delimiters.createFrom(userInput))
//                .isInstanceOf(IllegalArgumentException.class)
//                .hasMessageContaining("커스텀 구분자는 하나의 이상의 문자 혹은 공백을 입력할 수 없습니다");
//    } 커스텀 구분자 예외 던질 필요 없음. 그냥 양식에 맞지 않는 //abc\n 는 놔뒀다가 getNumberPart 메서드에서 자연스럽게 없어질거임.

    @Test
    void getNumberPart() {
        String userInput = "//;\n1;2,3:4";
        Delimiters delimiters = Delimiters.createFrom(userInput);

        assertThat(delimiters.getNumberPart(userInput)).isEqualTo("1;2,3:4");
    }

    @Test
    void extractNumberString() {
        String userInput1 = "//;\n1;2,3:4";
        String userInput2 = "1,2:3";
        Delimiters delimiters1 = Delimiters.createFrom(userInput1);
        Delimiters delimiters2 = Delimiters.createFrom(userInput2);
        String numberPart1 = delimiters1.getNumberPart(userInput1);
        String numberPart2 = delimiters2.getNumberPart(userInput2);

        assertThat(delimiters1.extractNumberString(numberPart1)).isEqualTo(List.of("1", "2", "3", "4"));
        assertThat(delimiters2.extractNumberString(numberPart2)).isEqualTo(List.of("1", "2", "3"));
    }
}