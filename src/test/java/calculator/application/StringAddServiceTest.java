package calculator.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import calculator.domain.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringAddServiceTest {


    private final StringAddService service = new StringAddService(new Calculator());

    @Test
    @DisplayName("Calculator를 주입 받아 StringAddService 객체를 성공적으로 생성할 수 있다.")
    void should_create_string_add_service() {
        StringAddService service = new StringAddService(new Calculator());
    }

    @Test
    @DisplayName("빈 문자열을 입력하면 0을 반환한다.")
    void should_return_zero_for_empty_string() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("");
        assertEquals(0, result);
    }

    @Test
    @DisplayName("숫자 하나를 문자열로 입력하면 해당 숫자를 반환한다.")
    void should_return_number_for_single_input() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("5");
        assertEquals(5, result);
    }

    @Test
    @DisplayName("null을 입력하면 0을 반환한다.")
    void should_return_zero_for_null_input() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add(null);
        assertEquals(0, result);
    }

    @Test
    @DisplayName("숫자 이외의 문자열을 입력하면 NumberFormatException을 던진다.")
    void should_throw_exception_for_non_numeric_input() {
        StringAddService service = new StringAddService(new Calculator());

        assertThrows(NumberFormatException.class, () -> {
            service.add("abc");
        });
    }

    @Test
    @DisplayName(", 구분자가 있는 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_delimiters_with_comma() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("1,2,3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("구분자 사이에 공백이 있는 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_whitespace() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add(" 1 , 2 , 3 ");
        assertEquals(6, result);
    }

    @Test
    @DisplayName(" : 구분자가 있는 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_delimiters_with_colon() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("1:2:3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("쉼표와 콜론 구분자가 혼합된 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_mixed_delimiters() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("1,2:3,4:5");
        assertEquals(15, result);
    }

    @Test
    @DisplayName("구분자 사이에 공백이 혼합된 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_mixed_delimiters_and_whitespace() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add(" 1 , 2 : 3 , 4 : 5 ");
        assertEquals(15, result);
    }

    @Test
    @DisplayName("음수를 포함한 문자열을 입력하면 예외가 발생한다.")
    void should_add_numbers_with_negatives() {
        StringAddService service = new StringAddService(new Calculator());
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("1,-2,3");
        });
    }

    @Test
    @DisplayName("커스텀 구분자가 있는 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_custom_delimiter() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("//;\\n1;2;3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("커스텀 구분자 사이에 공백이 있는 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_custom_delimiter_and_whitespace() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("//;\\n 1 ; 2 ; 3 ");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("커스텀 구분자와 기본 구분자가 혼합된 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_custom_and_default_delimiters() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("//;\\n1;2,3:4");
        assertEquals(10, result);
    }

    @Test
    @DisplayName("커스텀 구분자와 기본 구분자 사이에 공백이 혼합된 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_custom_and_default_delimiters_and_whitespace() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("//;\\n 1 ; 2 , 3 : 4 ");
        assertEquals(10, result);
    }

    @Test
    @DisplayName("커스텀 구분자가 두 글자 이상인 경우에도 정상적으로 동작한다.")
    void should_add_numbers_with_multi_char_custom_delimiter() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("//***\\n1***2***3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("커스텀 구분자가 특수문자인 경우에도 정상적으로 동작한다.")
    void should_add_numbers_with_special_char_custom_delimiter() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("//.$.\\n1.$.2.$.3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("커스텀 구분자가 두 글자 이상이고 기본 구분자가 있는 경우에도 정상적으로 동작한다.")
    void should_add_numbers_with_multi_char_custom_and_default_delimiters() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("//***\\n1***2,3:4");
        assertEquals(10, result);
    }

    @Test
    @DisplayName("커스텀 구분자가 있고 음수가 포함된 경우 예외가 발생한다.")
    void should_throw_exception_with_custom_delimiter_and_negatives() {
        StringAddService service = new StringAddService(new Calculator());
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("//;\\n1;-2;3");
        });
    }

    @Test
    @DisplayName("커스텀 구분자가 특수문자이고 음수가 포함된 경우 예외가 발생한다.")
    void should_throw_exception_with_special_char_custom_delimiter_and_negatives() {
        StringAddService service = new StringAddService(new Calculator());
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("//.$.\\n1.$.-2.$.3");
        });
    }

    @Test
    @DisplayName("커스텀 구분자가 두 글자 이상이고 음수가 포함된 경우 예외가 발생한다.")
    void should_throw_exception_with_multi_char_custom_delimiter_and_negatives() {
        StringAddService service = new StringAddService(new Calculator());
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("//***\\n1***-2***3");
        });
    }

    @Test
    @DisplayName("커스텀 구분자와 기본 구분자가 혼합되고 음수가 포함된 경우 예외가 발생한다.")
    void should_throw_exception_with_custom_and_default_delimiters_and_negatives() {
        StringAddService service = new StringAddService(new Calculator());
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("//;\\n1;-2,3:4");
        });
    }

    @Test
    @DisplayName("입력 문자열이 모두 공백 문자일 때 0을 반환한다.")
    void should_return_zero_for_all_whitespace_string() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("     ");
        assertEquals(0, result);
    }

    @Test
    @DisplayName("연속된 구분자(빈 토큰)는 무시하고 합산한다")
    void should_ignore_empty_tokens_between_delimiters() {
        int result = service.add("1,,2,3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("커스텀 구분자 내에서도 빈 토큰을 무시한다")
    void should_ignore_empty_tokens_with_custom_delimiter() {
        int result = service.add("//;\\n1;;2;3;");
        assertEquals(6, result);
    }


    @Test
    @DisplayName("숫자가 아닌 값이 포함되면 예외를 던진다")
    void should_throw_when_non_number_token_exists() {
        assertThrows(NumberFormatException.class, () -> {
            service.add("1,2,three");
        });
    }
}