package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class ExtractedNumbersTest {

    @Test
    void negativeNumber_throwException() {
        List<Integer> negativeNumbers = List.of(-1, -2, 3);

        assertThatThrownBy(() -> new ExtractedNumbers(negativeNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("사용자는 음수를 입력할 수 없습니다");
    }

    @Test
    void positiveNumber_createSuccess() {
        List<Integer> positiveNumbers = List.of(1, 2, 3);
        
        assertDoesNotThrow(() -> new ExtractedNumbers(positiveNumbers));
    }

    @Test
    void sum() {
        List<Integer> positiveNumbers = List.of(1, 2, 3);
        ExtractedNumbers extractedNumbers = new ExtractedNumbers(positiveNumbers);
        
        assertThat(extractedNumbers.sum()).isEqualTo(6);
    }
}