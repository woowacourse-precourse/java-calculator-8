package calculator.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import calculator.domain.Calculator;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringAddServiceTest {

    public static final StringAddService service = new StringAddService(new Calculator());

    @Test
    @DisplayName("입력 문자열이 모두 공백 문자일 때 0을 반환한다.")
    void should_return_zero_for_all_whitespace_string() {
        int result = service.add("     ");
        assertEquals(0, result);
    }

    @Test
    @DisplayName("빈 문자열을 입력하면 0을 반환한다.")
    void should_return_zero_for_empty_string() {
        int result = service.add("");
        assertEquals(0, result);
    }

    @Test
    @DisplayName("허용되지 않은 구분자가 있는 문자열을 입력하면 예외가 발생한다.")
    void should_throw_exception_for_invalid_delimiter() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("1;2;3");
        });
    }

    @Test
    @DisplayName("숫자 하나를 문자열로 입력하면 해당 숫자를 반환한다.")
    void should_return_number_for_single_input() {
        int result = service.add("5");
        assertEquals(5, result);
    }

    @Test
    @DisplayName("null을 입력하면 0을 반환한다.")
    void should_return_zero_for_null_input() {
        int result = service.add(null);
        assertEquals(0, result);
    }

    @Test
    @DisplayName("숫자 이외의 문자열을 입력하면 예외가 발생한다.")
    void should_throw_exception_for_non_numeric_input() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("abc");
        });
    }

    @Test
    @DisplayName("기본 구분자만 입력한 경우 예외가 발생한다.")
    void should_throw_exception_for_only_default_delimiters() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.add(",,,:,,");
        });
    }

    @Test
    @DisplayName(", 구분자가 있는 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_delimiters_with_comma() {
        int result = service.add("1,2,3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("구분자 사이에 공백이 있는 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_whitespace() {
        int result = service.add(" 1 , 2 , 3 ");
        assertEquals(6, result);
    }

    @Test
    @DisplayName(" : 구분자가 있는 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_delimiters_with_colon() {
        int result = service.add("1:2:3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("쉼표와 콜론 구분자가 혼합된 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_mixed_delimiters() {
        int result = service.add("1,2:3,4:5");
        assertEquals(15, result);
    }

    @Test
    @DisplayName("구분자 사이에 공백이 혼합된 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_mixed_delimiters_and_whitespace() {
        int result = service.add(" 1 , 2 : 3 , 4 : 5 ");
        assertEquals(15, result);
    }

    @Test
    @DisplayName("커스텀 구분자가 있는 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_custom_delimiter() {
        int result = service.add("//;\\n1;2;3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("커스텀 구분자만 입력된 경우 예외가 발생한다.")
    void should_throw_exception_for_only_custom_delimiter() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("//;\\n;;;");
        });
    }

    @Test
    @DisplayName("커스텀 구분자 사이에 공백이 있는 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_custom_delimiter_and_whitespace() {
        int result = service.add("//;\\n 1 ; 2 ; 3 ");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("커스텀 구분자와 기본 구분자가 혼합된 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_custom_and_default_delimiters() {
        int result = service.add("//;\\n1;2,3:4");
        assertEquals(10, result);
    }

    @Test
    @DisplayName("커스텀 구분자와 기본 구분자 사이에 공백이 혼합된 문자열을 입력하면 해당 숫자들의 합을 반환한다.")
    void should_add_numbers_with_custom_and_default_delimiters_and_whitespace() {
        int result = service.add("//;\\n 1 ; 2 , 3 : 4 ");
        assertEquals(10, result);
    }

    @Test
    @DisplayName("커스텀 구분자가 두 글자 이상인 경우에도 정상적으로 동작한다.")
    void should_add_numbers_with_multi_char_custom_delimiter() {
        int result = service.add("//***\\n1***2***3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("커스텀 구분자가 특수문자인 경우에도 정상적으로 동작한다.")
    void should_add_numbers_with_special_char_custom_delimiter() {
        int result = service.add("//.$.\\n1.$.2.$.3");
        assertEquals(6, result);
    }

    @Test
    @DisplayName("커스텀 구분자가 두 글자 이상이고 기본 구분자가 있는 경우에도 정상적으로 동작한다.")
    void should_add_numbers_with_multi_char_custom_and_default_delimiters() {
        int result = service.add("//***\\n1***2,3:4");
        assertEquals(10, result);
    }

    @Test
    @DisplayName("음수를 포함한 문자열을 입력하면 예외가 발생한다.")
    void should_add_numbers_with_negatives() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("1,-2,3");
        });
    }

    @Test
    @DisplayName("커스텀 구분자가 있고 음수가 포함된 경우 예외가 발생한다.")
    void should_throw_exception_with_custom_delimiter_and_negatives() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("//;\\n1;-2;3");
        });
    }

    @Test
    @DisplayName("커스텀 구분자가 특수문자이고 음수가 포함된 경우 예외가 발생한다.")
    void should_throw_exception_with_special_char_custom_delimiter_and_negatives() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("//.$.\\n1.$.-2.$.3");
        });
    }

    @Test
    @DisplayName("커스텀 구분자가 두 글자 이상이고 음수가 포함된 경우 예외가 발생한다.")
    void should_throw_exception_with_multi_char_custom_delimiter_and_negatives() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("//***\\n1***-2***3");
        });
    }

    @Test
    @DisplayName("커스텀 구분자와 기본 구분자가 혼합되고 음수가 포함된 경우 예외가 발생한다.")
    void should_throw_exception_with_custom_and_default_delimiters_and_negatives() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("//;\\n1;-2,3:4");
        });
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
        assertThrows(IllegalArgumentException.class, () -> {
            service.add("1,2,three");
        });
    }

    @Test
    @DisplayName("정수 오버플로우가 발생하면 예외를 던진다.")
    void should_throw_exception_on_overflow() {
        StringAddService service = new StringAddService(new Calculator());
        assertThrows(IllegalStateException.class, () -> {
            service.add(Integer.MAX_VALUE + ",1");
        });
    }

    @Test
    @DisplayName("입력 리스트에 null 값이 포함되면 예외를 던진다.")
    void should_throw_exception_when_null_element_exists() {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.add(Arrays.asList(1, null, 2));
        });
    }
}