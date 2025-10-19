package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class InputTest {

    @Test
    void 커스텀_구분자가_있을_경우_정상_파싱을_확인한다() {
        // given
        String origin = "//;\\n1;2;3" ;
        Input input = new Input(origin);

        // when
        input.updateValue();
        String result = input.getValue();

        // then
        assertThat(result).isEqualTo("1;2;3");
    }

    @Test
    void 기본_구분자만_있을_경우_파싱을_하지_않는다() {
        // given
        String origin = "1:2:3" ;
        Input input = new Input(origin);

        // when
        input.updateValue();
        String result = input.getValue();

        // then
        assertThat(result).isEqualTo(origin);
    }

}
