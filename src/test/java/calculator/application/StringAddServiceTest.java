package calculator.application;

import calculator.domain.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringAddServiceTest {

    @Test
    @DisplayName("Calculator를 주입 받아 StringAddService 객체를 성공적으로 생성할 수 있다.")
    void should_create_string_add_service() {
        StringAddService service = new StringAddService(new Calculator());
    }

}