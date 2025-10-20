package calculator.parser.util;

import calculator.exception.IllegalArgumentExceptionEnum;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CustomDelimiterParserTest {

    @Test
    @DisplayName("단일 커스텀 구분자 파싱")
    void parseSingleCustom() throws Exception {
        CustomDelimiterParser customDelimiterParser = new CustomDelimiterParser("//", "\\n");
        String input = "//;\\n1;2;3";

        List<Character> delimiters = customDelimiterParser.getDelimiters(input);
        assertEquals(';', delimiters.get(0));
    }

    @Test
    @DisplayName("다중 커스텀 구분자 파싱")
    void parseMultiCustom() throws Exception {
        CustomDelimiterParser customDelimiterParser = new CustomDelimiterParser("//", "\\n");
        String input = "//;\\n//.\\n1;2;3";
        List<Character> delimiters = customDelimiterParser.getDelimiters(input);
        Assertions.assertThat(delimiters).hasSize(2);
    }

    @Test
    @DisplayName("문자열 커스텀 구분자 파싱 시 예외 발생")
    void stringCustomException() throws Exception {
        CustomDelimiterParser customDelimiterParser = new CustomDelimiterParser("//", "\\n");
        String input = "//;.\\n1;2;3";
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> customDelimiterParser.getDelimiters(input));
        assertEquals(IllegalArgumentExceptionEnum.INVALID_LENGTH.getMessage(), e.getMessage());
    }

    @Test
    @DisplayName("빈 커스텀 구분자 파싱 시 예외 발생")
    void emptyCustomException() throws Exception {
        CustomDelimiterParser customDelimiterParser = new CustomDelimiterParser("//", "\\n");
        String input = "//\\n1;2;3";
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> customDelimiterParser.getDelimiters(input));
        assertEquals(IllegalArgumentExceptionEnum.INVALID_LENGTH.getMessage(), e.getMessage());
    }

    @Test
    @DisplayName("숫자 커스텀 구분자 파싱 시 예외 발생")
    void numberCustomException() throws Exception {
        CustomDelimiterParser customDelimiterParser = new CustomDelimiterParser("//", "\\n");
        String input = "//1\\n1;2;3";
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> customDelimiterParser.getDelimiters(input));
        assertEquals(IllegalArgumentExceptionEnum.DIGIT_NOT_ALLOWD.getMessage(), e.getMessage());
    }
}