package calculator.view;

import calculator.model.Separator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class ValidationTest
{
    private Validation validation;

    @BeforeEach
    void setUp()
    {
        validation = new Validation();
    }

    @Nested
    @DisplayName("빈 문자열 검증")
    class 빈_문자열_검증
    {
        @Test
        @DisplayName("빈 문자열의 경우")
        void 빈_문자열의_경우()
        {
            String input = "";

            assertThatIllegalArgumentException()
                    .isThrownBy(()->validation.isEmpty(input))
                    .withMessageContaining(ErrorMessage.ERROR.getMessage()+ErrorMessage.EMPTY);
        }

        @Test
        @DisplayName("문자열이 존재")
        void 문자열_존재()
        {
            String input = "1,2:3";

            boolean result = validation.isEmpty(input);
            assertThat(result).isFalse();
        }
    }
}
