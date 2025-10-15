package calculator.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DefaultParserTest {
    private Parser parser;

    @BeforeEach
    void setUp(){
        parser = new DefaultParser();
    }

    @Test
    @DisplayName("쉼표와 콜론이 섞인 문자열 테스트")
    void 쉼표와_콜론() {
        String input = "1,2:3";

        List<Integer> result = parser.parse(input);

        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    @DisplayName("쉼표와 콜론이 아닐 경우 예외처리 테스트")
    void 쉼표와_콜론이_아닐경우(){
        String input = "1,2;3";

        assertThatThrownBy(()->parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자로 변환할 수 없는 값이 포함되어 있습니다.");
    }
}
