package calculator.view;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.assertj.core.api.Assertions.assertThat;

class InputViewTest {

    @Test
    @DisplayName("InputView 인스턴스를 생성할 수 있다")
    void InputView_생성() {
        InputView inputView = new InputView();
        
        assertThat(inputView).isNotNull();
    }
}
