package calculator.port.in;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


class ParserTest {
    @Test
    @DisplayName("null인경우는 예외를 반환한다")
     void test1(){
        Assertions.assertThatThrownBy(()->new Parser().parseLongs(null)).isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    @DisplayName("비어 있으면 0이 나온다.")
    void test10(){
        for (String readLine : List.of("", " ")) {
            List<Long> expected = List.of(0L);
            List<Long> result = new Parser().parseLongs(readLine);
            Assertions.assertThat(result).isEqualTo(expected);
        }
    }



    @ParameterizedTest
    @CsvSource(value = {
            "1,2,4",
            "1:3",
            "1:3,2",
            "10:3,20",
    },delimiter = ' ')
    @DisplayName(",나:만 있으면 분리가능하다.")
    void test3(String readLine){
        Assertions.assertThatCode(()->new Parser().parseLongs(readLine)).doesNotThrowAnyException();
    }
    @Test
    @DisplayName("분리가능하면 원하는값이나온다.")
    void test4(){
        String readLine = "1:3,2";
        List<Long> expected = List.of(1L, 3L,2L);

        List<Long> result = new Parser().parseLongs(readLine);

        Assertions.assertThat(result).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource(value = {
            "//;\\n1",
            "100",
    },delimiter = ' ')
    @DisplayName("숫자가 하나일경우 분리자가 없어도 분리가능하다.")
    void test5(String readLine){
        Assertions.assertThatCode(()->new Parser().parseLongs(readLine)).doesNotThrowAnyException();
    }



    @ParameterizedTest
    @CsvSource(value = {
            "//;\\n1;2,4",
            "//;\\n1;2:4",
            "//-\\n1-2,4",
            "//-\\n1-2:4",
    },delimiter = ' ')
    @DisplayName("//\\n 안에 있는 특수문자인 경우 분리가능하다.")
    void test4(String readLine){
        Assertions.assertThatCode(()->new Parser().parseLongs(readLine)).doesNotThrowAnyException();
    }



    @ParameterizedTest
    @CsvSource(value = {
            "1,2:3/4",
            "1,2/3",
            "1,:3",
            "//1,2,3",
            "\\n1,2,3",
            "1//;\\n;2;3",
            "//;\\n1:2/3",
            "qwe",
            "qwerqwer",
            "//;\\n1;",
            "100:",
            "100,",
            ":100",
            "0"
    },delimiter = ' ')
    @DisplayName("조건에 맞지않으면, 예외를 반환한다")
    void test2(String readLine){
        Assertions.assertThatCode(()->new Parser().parseLongs(readLine)).isInstanceOf(IllegalArgumentException.class);
    }

}