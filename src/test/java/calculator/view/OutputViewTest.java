package calculator.view;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {

    @Test
    @DisplayName("OutputView 인스턴스를 생성할 수 있다")
    void OutputView_생성() {
        OutputView outputView = new OutputView();
        
        assertThat(outputView).isNotNull();
    }
}
