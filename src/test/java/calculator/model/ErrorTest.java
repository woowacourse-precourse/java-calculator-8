package calculator.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class ErrorTest {
    @Test
    void 숫자가_아닌_문자가_포함된_경우_예외가_발생한다() {
        // Given
        Extractor extractor = new Extractor();
        String expression = "2,a,b,5";

        // When & Then
        assertThatThrownBy(() -> extractor.extractNumbers(expression))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] : 숫자가 아닌 문자가 포함되어 있습니다.");
    }

    @Test
    void 음수가_포함된_경우_예외가_발생한다() {
        // Given
        Extractor extractor = new Extractor();
        String expression = "1,2,3,4,-5";

        // When & Then
        assertThatThrownBy(() -> extractor.extractNumbers(expression))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 음수는 입력할 수 없습니다");
    }
}
