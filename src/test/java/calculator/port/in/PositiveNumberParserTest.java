package calculator.port.in;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PositiveNumberParserTest {
    @Test
    @DisplayName("비어 있으면 0이 나온다.")
    void test10(){
        for (String readLine : List.of("", " ")) {
            List<Long> expected = List.of(0L);
            List<Long> result = new PositiveNumberParser().parseLongs(readLine);
            Assertions.assertThat(result).isEqualTo(expected);
        }
    }
    @ParameterizedTest
    @CsvSource(value = {
            "1,2,0",
            "1,2,-1",
    },delimiter = '+')
    @DisplayName("값에 양수가 아닌값이 있다면 예외가 나온다.")
    void test10(String readLine){
        Assertions.assertThatThrownBy(()->new PositiveNumberParser().parseLongs(readLine)).isInstanceOf(IllegalArgumentException.class);
    }

}