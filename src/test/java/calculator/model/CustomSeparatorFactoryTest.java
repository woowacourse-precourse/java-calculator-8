package calculator.model;

import java.util.List;
import java.util.stream.Stream;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CustomSeparatorFactoryTest {

    @ParameterizedTest
    @MethodSource("커스텀_구분자가_없는_입력")
    void 빈_구분자_리스트를_생성합니다(String input) {
        //given
        CalculatorValue value = CalculatorValue.from(input);
        CustomSeparatorFactory factory = CustomSeparatorFactory.from(value);

        //when
        List<Separator> actual = factory.create();

        //then
        Assertions.assertThat(actual)
                .isEmpty();
    }

    @ParameterizedTest
    @MethodSource("커스텀_구분자가_있는_입력")
    void 커스텀_구분자_리스트를_생성합니다(String input, List<Character> exptected) {
        //given
        CalculatorValue value = CalculatorValue.from(input);

        //when
        CustomSeparatorFactory factory = CustomSeparatorFactory.from(value);
        List<Separator> actual = factory.create();

        //then
        Assertions.assertThat(actual)
                .extracting("value")
                .isEqualTo(exptected);
    }

    private static Stream<Arguments> 커스텀_구분자가_없는_입력() {
        return Stream.of(
                Arguments.arguments("//\\n1"),
                Arguments.arguments("1:2:3")
        );
    }

    private static Stream<Arguments> 커스텀_구분자가_있는_입력() {
        return Stream.of(
                Arguments.arguments("//;\\n1", List.of(';')),
                Arguments.arguments("//;:^\\n1", List.of(';', ':', '^'))
        );
    }
}
