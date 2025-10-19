package calculator.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimiterFactoryTest {

    private final DelimiterFactory delimiterFactory = new DelimiterFactory();

    @DisplayName("커스텀 구분자를 지정 했을 경우 기본 구분자 2개와 커스텀 구분자가 List로 반환 된다.")
    @Test
    void 커스텀_구분자와_기본구분자를_리스트로_반환() {
        // given
        String teat = "//!@\\n1!2@3#4$5%6^7&8*9";

        // when
        List<Delimiter> delimiters = delimiterFactory.getDelimiters(teat);

        // then
        Assertions.assertThat(delimiters.size()).isEqualTo(4);
    }

}