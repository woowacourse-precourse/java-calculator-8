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
                    .withMessageContaining(ErrorMessage.ERROR.getMessage()+ErrorMessage.EMPTY.getMessage());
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

    @Nested
    @DisplayName("구분자 사이에 숫자가 없는 경우")
    class 구분자_사이에_숫자가_없는_경우
    {
        @Test
        @DisplayName("빈 문자열의 경우")
        void 빈_문자열의_경우()
        {
            String[] inputs = new String[3];

            inputs[0] = "";
            inputs[1] = "2";
            inputs[2] = "3";

            assertThatIllegalArgumentException()
                    .isThrownBy(()->validation.withoutNumber(inputs))
                    .withMessageContaining(ErrorMessage.ERROR.getMessage()+ErrorMessage.WITHOUTNUMBER.getMessage());
        }

        @Test
        @DisplayName("모든 숫자가 존재")
        void 모든_숫자가_존재()
        {
            String[] inputs = new String[3];

            inputs[0] = "1";
            inputs[1] = "2";
            inputs[2] = "3";

            boolean result = validation.withoutNumber(inputs);
            assertThat(result).isFalse();
        }
    }

    @Nested
    @DisplayName("음수 검증")
    class 음수_검증
    {
        @Test
        @DisplayName("음수의 경우")
        void 음수의_경우()
        {
            int input = -3;

            assertThatIllegalArgumentException()
                    .isThrownBy(()->validation.isNegative(input))
                    .withMessageContaining(ErrorMessage.ERROR.getMessage()+ErrorMessage.NEGATIVE.getMessage());
        }

        @Test
        @DisplayName("모든 숫자가 존재")
        void 정상()
        {
            int input = 3;

            boolean result = validation.isNegative(input);
            assertThat(result).isFalse();
        }
    }

    @Nested
    @DisplayName("숫자 혹은 문자 검증")
    class 숫자_혹은_문자_검증
    {
        @Test
        @DisplayName("문자의 경우")
        void 문자의_경우()
        {
            String input = "A";

            assertThatIllegalArgumentException()
                    .isThrownBy(()->validation.isString(input))
                    .withMessageContaining(ErrorMessage.ERROR.getMessage()+ErrorMessage.STRING.getMessage());
        }

        @Test
        @DisplayName("숫자의 경우")
        void 숫자의_경우()
        {
            String input = "3";

            int result = validation.isString(input);
            assertThat(result).isEqualTo(3);
        }
    }

    @Nested
    @DisplayName("커스텀 구분자가 시작된후 종료 되었는지 여부")
    class 커스텀_구분자가_시작된후_종료_되었는지_여부
    {
        @Test
        @DisplayName("종료되지 않은 경우")
        void 종료되지_않은_경우()
        {
            int input = -1;

            assertThatIllegalArgumentException()
                    .isThrownBy(()->validation.withoutEnd(input))
                    .withMessageContaining(ErrorMessage.ERROR.getMessage()+ErrorMessage.WITHOUTEND.getMessage());
        }

        @Test
        @DisplayName("종료된 경우")
        void 종료된_경우()
        {
            int input = 3;

            boolean result = validation.withoutEnd(input);
            assertThat(result).isFalse();
        }
    }
}
