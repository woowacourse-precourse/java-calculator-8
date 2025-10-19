package Validation;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class SentenceValidationTest {
    final SentenceValidation sentenceValidation = new SentenceValidation();

    @Test
    void 커스텀_구분자_실패_테스트() {
        //given
        String sentence = "1,2*3";
        List<Character> separators = Arrays.asList(',', ':');

        //when, then
        assertSimpleTest(() ->
                assertThatThrownBy(() -> sentenceValidation.isAllValidSeparator(sentence, separators))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_성공_테스트() {
        //given
        String sentence = "1,2*3&4k5";
        List<Character> separators = Arrays.asList(',', ':', '*', '&', 'k');

        //when, then
        assertSimpleTest(() -> sentenceValidation.isAllValidSeparator(sentence, separators));
    }
}