package calculator.application;

import calculator.domain.Calculator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringAddServiceTest {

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
        Assertions.assertEquals(0, result);
    }

    @Test
    @DisplayName("숫자 하나를 문자열로 입력하면 해당 숫자를 반환한다.")
    void should_return_number_for_single_input() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add("5");
        Assertions.assertEquals(5, result);
    }

    @Test
    @DisplayName("null을 입력하면 0을 반환한다.")
    void should_return_zero_for_null_input() {
        StringAddService service = new StringAddService(new Calculator());
        int result = service.add(null);
        Assertions.assertEquals(0, result);
    }
}