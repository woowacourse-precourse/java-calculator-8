package calculator.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class CustomParserTest {

    private Parser parser;

    @BeforeEach
    void setUp(){
        parser = new CustomParser();
    }

    @Test
    @DisplayName("커스텀 파서 테스트")
    void 커스텀_문자열(){
        String input = "//;\n1;2;3";

        List<Integer> result = parser.parse(input);

        assertThat(result).containsExactly(1,2,3);
    }

    @Test
    @DisplayName("예외처리 테스트")
    void 커스텀_구분자_형식_테스트(){
        String input = "/;\n1,2;3";

        assertThatThrownBy(()->parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("올바른 커스텀 구분자 형식이 아닙니다.");
    }

}