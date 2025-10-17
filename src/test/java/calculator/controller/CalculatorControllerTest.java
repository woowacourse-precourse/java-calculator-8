package calculator.controller;

import calculator.parser.CustomParser;
import calculator.parser.DefaultParser;
import calculator.parser.Parser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CalculatorControllerTest {

    private final CalculatorController controller = new CalculatorController();

    @Test
    @DisplayName("[SUCCESS] 입력값이 숫자로 시작하는 경우, 기본 구분자로 정상 파싱한다")
    void input_start_with_number() {
        // given
        String input = "1:23,345";

        // when
        Parser parser = controller.createParser(input);

        // then
        assertThat(parser).isInstanceOf(DefaultParser.class);
    }


    @Test
    @DisplayName("[SUCCESS] 입력값이 empty인 경우, DefaultParser 객체를 반환한다")
    void input_blank() {
        // given
        String input = "";

        // when
        Parser parser = controller.createParser(input);

        // then
        assertThat(parser).isInstanceOf(DefaultParser.class);
    }

    @Test
    @DisplayName("[SUCCESS] 입력값이 기본 구분자로 시작하는 경우, 기본 구분자로 정상 파싱한다")
    void input_start_with_delimiter() {
        // given
        String input = ":1:23,345";

        // when
        Parser parser = controller.createParser(input);

        // then
        assertThat(parser).isInstanceOf(DefaultParser.class);
    }

    @Test
    @DisplayName("[SUCCESS] 입력값이 커스텀 구분자 지정 문자(//)로 시작하는 경우, 커스텀 구분자가 추가로 등록된다")
    void input_start_with_custom() {
        // given
        String input = "//^\\n12:41,85^7";

        // when
        Parser parser = controller.createParser(input);

        // then
        assertThat(parser).isInstanceOf(CustomParser.class);
    }

    @Test
    @DisplayName("[ERROR] 입력값이 허용값 외의 문자로 시작하는 경우, 오류가 발생한다")
    void input_start_with_etc_error() {
        // given
        String input = ">12:41,85^7";

        // when & then
        assertThatThrownBy(() -> controller.createParser(input))
                .hasMessageContaining("[ERROR] 입력 형식에 맞지 않습니다.");
    }


    @Test
    @DisplayName("[SUCCESS] 띄어쓰기(' ')도 커스텀 구분자가 될 수 있다.")
    void space_can_be_delimiter() {
        // given
        String input = "// \\n12 41 85 7";

        // when
        Parser parser = controller.createParser(input);

        // then
        assertThat(parser).isInstanceOf(CustomParser.class);
    }


    @Test
    @DisplayName("[SUCCESS] 쉼표(,) 또는 콜론(:)이 온 경우, 예외가 발생하지 않는다")
    void comma_or_colon_should_not_throw_exception() {
        // given
        String input = "//,\\n124,12:75,92";

        // when
        Parser parser = controller.createParser(input);

        // then
        assertThat(parser).isInstanceOf(CustomParser.class);
    }

    @Test
    @DisplayName("[ERROR] 음수가 있으면, 예외가 발생한다.")
    void negative_throw_exception() {
        // given
        String[] split = {"-12", "12", "-48"};

        // when & then
        assertThatThrownBy(() -> controller.getNumbers(split))
                .hasMessageContaining("[ERROR] 음수는 계산할 수 없습니다.");

    }

    @Test
    @DisplayName("[ERROR] 숫자가 아닌 문자가 있으면, 예외가 발생한다.")
    void not_number_throw_exception() {
        // given
        String[] split = {")", "645", "8"};

        // when & then
        assertThatThrownBy(() -> controller.getNumbers(split))
                .hasMessageContaining("[ERROR] 숫자가 아닌 문자가 입력되었습니다");

    }


    @Test
    @DisplayName("[SUCCESS] 모두 0 또는 양의 정수이 경우, List<Integer>로 변환 후 반환한다")
    void all_numbers_are_non_negative() {
        // given
        String[] split = {"092", "645", "8"};

        // when
        List<Integer> numbers = controller.getNumbers(split);

        // then
        assertThat(numbers).isEqualTo(List.of(92, 645, 8));
    }

    @Test
    @DisplayName("[SUCCESS] List<Integer>의 모든 정수들을 합하여 합한 값을 반환한다")
    void sum_all_numbers() {
        // given
        List<Integer> numbers = List.of(213, 354, 132, 86, 231, 43, 7, 8, 2);

        // when
        int sum = controller.sum(numbers);

        // then
        assertThat(sum).isEqualTo(1076);
    }
}
