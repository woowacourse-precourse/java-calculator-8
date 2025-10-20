package calculator.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SeparatorsTest {

    @ParameterizedTest
    @MethodSource("커스텀_구분자가_없는_입력")
    void 커스텀_구분자가_없는_문자열을_분리합니다(String input, List<String> expected) {
        //given
        CalculatorValue value = CalculatorValue.from(input);
        List<SeparatorFactory> factories = createFactories(value);
        Separators separators = Separators.from(factories);

        //when
        List<String> actual = separators.separate(value);

        //then
        assertThat(actual).containsExactlyInAnyOrderElementsOf(
                expected
        );
    }

    @ParameterizedTest
    @MethodSource("커스텀_구분자가_있는_입력")
    void 커스텀_구분자가_있는_문자열을_분리합니다(String input, List<String> expected) {
        //given
        CalculatorValue value = CalculatorValue.from(input);
        List<SeparatorFactory> factories = createFactories(value);
        Separators separators = Separators.from(factories);

        //when
        List<String> actual = separators.separate(value);

        //then
        assertThat(actual).containsExactlyInAnyOrderElementsOf(
                expected
        );
    }

    private static Stream<Arguments> 커스텀_구분자가_없는_입력() {
        return Stream.of(
                Arguments.arguments("1:2:3",
                        List.of("1", "2", "3")),
                Arguments.arguments("1:2,3",
                        List.of("1", "2", "3")),
                Arguments.arguments("//\\n1",
                        List.of("1"))
        );
    }

    private static Stream<Arguments> 커스텀_구분자가_있는_입력() {
        return Stream.of(
                Arguments.arguments("//;\\n1;2:3",
                        List.of("1", "2", "3")),
                Arguments.arguments("//;^\\n1;2^3:4",
                        List.of("1", "2", "3", "4"))
        );
    }

    private List<SeparatorFactory> createFactories(CalculatorValue value) {
        return List.of(
                new DefaultSeparatorFactory(),
                CustomSeparatorFactory.from(value)
        );
    }
}
