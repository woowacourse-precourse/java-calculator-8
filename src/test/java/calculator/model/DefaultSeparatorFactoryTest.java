package calculator.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultSeparatorFactoryTest {
    @Test
    void 기본_구분자를_생성합니다() {
        // given
        var factory = new DefaultSeparatorFactory();

        // when
        List<Separator> separators = factory.create();

        // then
        assertThat(separators).containsExactly(
                Separator.of(','),
                Separator.of(':')
        );
    }
}
