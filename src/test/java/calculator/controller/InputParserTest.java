package calculator.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputParserTest {

    private InputParser parser;

    @BeforeEach
    void setUp() {
        parser = new InputParser();
    }

    @Test
    @DisplayName("커스텀 구분자가 있는 입력을 파싱한다")
    void parseWithCustomDelimiter() {
        ParsedInput result = parser.parse("//;\\n1;2;3");

        assertThat(result.expression()).isEqualTo("1;2;3");
        assertThat(result.customDelimiter()).isEqualTo(";");
    }

    @Test
    @DisplayName("여러 글자 커스텀 구분자를 파싱한다")
    void parseWithMultiCharacterCustomDelimiter() {
        ParsedInput result = parser.parse("//abc\\n1abc2abc3");

        assertThat(result.expression()).isEqualTo("1abc2abc3");
        assertThat(result.customDelimiter()).isEqualTo("abc");
    }

    @Test
    @DisplayName("커스텀 구분자가 없는 입력을 파싱한다")
    void parseWithoutCustomDelimiter() {
        ParsedInput result = parser.parse("1,2,3");

        assertThat(result.expression()).isEqualTo("1,2,3");
        assertThat(result.customDelimiter()).isNull();
    }

    @Test
    @DisplayName("//로 시작하지만 \\n이 없으면 예외를 발생시킨다")
    void parseWithoutNewline() {
        assertThatThrownBy(() -> parser.parse("//;1;2;3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("커스텀 구분자 형식이 올바르지 않습니다");
    }

    @Test
    @DisplayName("특수문자 커스텀 구분자를 파싱한다")
    void parseWithSpecialCharacterDelimiter() {
        ParsedInput result = parser.parse("//.\\n1.2.3");

        assertThat(result.expression()).isEqualTo("1.2.3");
        assertThat(result.customDelimiter()).isEqualTo(".");
    }
}
