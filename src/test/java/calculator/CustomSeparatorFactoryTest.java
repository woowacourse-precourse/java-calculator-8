package calculator;

import java.util.List;
import java.util.stream.Stream;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CustomSeparatorFactoryTest {

    @ParameterizedTest
    @MethodSource("커스텀_생성자가_없는_입력")
    void 커스텀_생성자가_없는_입력이면_빈_구분자_리스트를_생성합니다(CalculatorValue value) {
        //given
        CustomSeparatorFactory result = CustomSeparatorFactory.from(value);

        //when
        List<Separator> actual = result.create();

        //then
        Assertions.assertThat(actual)
                .isEmpty();
    }

    @ParameterizedTest
    @MethodSource("커스텀_생성자가_있는_입력")
    void 커스텀_생성자가_있는_입력이면_커스텀_구분자_리스트를_생성합니다(CalculatorValue value, List<Character> exptected) {
        //given
        CustomSeparatorFactory result = CustomSeparatorFactory.from(value);

        //when
        List<Separator> actual = result.create();

        //then
        Assertions.assertThat(actual)
                .extracting("value")
                .isEqualTo(exptected);
    }

    private static Stream<Arguments> 커스텀_생성자가_없는_입력() {
        return Stream.of(
                Arguments.arguments(CalculatorValue.from("//\\n1")),
                Arguments.arguments(CalculatorValue.from("1:2:3"))
        );
    }

    private static Stream<Arguments> 커스텀_생성자가_있는_입력() {
        return Stream.of(
                Arguments.arguments(CalculatorValue.from("//;\\n1"), List.of(';')),
                Arguments.arguments(CalculatorValue.from("//;:^\\n1"), List.of(';', ':', '^'))
        );
    }
}
