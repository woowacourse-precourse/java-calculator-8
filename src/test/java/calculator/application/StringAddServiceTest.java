package calculator.application;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringAddServiceTest {

    @Test
    @DisplayName("StringAddService 객체를 성공적으로 생성할 수 있다.")
    void should_create_string_add_service() {
        StringAddService service = new StringAddService();
    }

}