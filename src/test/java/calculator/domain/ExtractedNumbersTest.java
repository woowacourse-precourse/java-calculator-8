package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class ExtractedNumbersTest {


    @Test
    void negativeNumber_throwsException() {
        List<Double> negativeNumbers = List.of(-1d, -2d, 3d);

        IllegalArgumentException illegalArgumentException = assertThrows(IllegalArgumentException.class, () -> {
            new ExtractedNumbers(negativeNumbers);
        });
        String message = illegalArgumentException.getMessage();
        assertEquals("사용자는 음수를 입력할 수 없습니다", message);

        assertThatThrownBy(() -> new ExtractedNumbers(negativeNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("사용자는 음수를 입력할 수 없습니다");
    }

    @Test
    void sum() {
        List<Double> numbers = List.of(1d, 2d, 3d);
        ExtractedNumbers extractedNumbers = new ExtractedNumbers(numbers);

        double result = extractedNumbers.sum();

        assertThat(result).isEqualTo(6d);
    }

    @Test
    void empty() {
        List<Double> emptyNumbers = List.of();
        ExtractedNumbers extractedNumbers = new ExtractedNumbers(emptyNumbers);

        double result = extractedNumbers.sum();

        assertThat(result).isEqualTo(0);
    }
}