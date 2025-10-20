package calculator.model;

import java.util.List;
import java.util.stream.Stream;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class NumbersTest {

    @Nested
    class 생성_테스트 {
        @Test
        void 문자열로_생성합니다() {
            //given
            List<String> value = List.of("1", "2", "3");

            //expected
            Assertions.assertThatCode(() -> Numbers.from(value))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @MethodSource("양수가_아닌_수들")
        void 양수가_아닌_수가_포함되어_있으면_예외가_발생합니다(List<String> values) {
            //expected
            Assertions.assertThatThrownBy(() -> Numbers.from(values))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("숫자는 양수여야 합니다.");
        }


        private static Stream<Arguments> 양수가_아닌_수들() {
            return Stream.of(
                    Arguments.arguments(List.of("-1","2", "3")),
                    Arguments.arguments(List.of("0","1", "2"))
            );
        }
    }

    @Nested
    class 값_더하기_테스트 {

        @Test
        void 숫자들의_값을_총합을_구합니다() {
            //given
            List<String> values = List.of("1", "2", "3");
            Numbers numbers = Numbers.from(values);

            //when
            String actual = numbers.sum();

            //then
            Assertions.assertThat(actual).isEqualTo("6");
        }

        @Test
        void 숫자가_하나도_없으면_0을_반환합니다() {
            //given
            List<String> values = List.of();
            Numbers numbers = Numbers.from(values);

            //when
            String actual = numbers.sum();

            //then
            Assertions.assertThat(actual).isEqualTo("0");
        }
    }
}
