package study;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class StringTest {
    @Test
    void matches_형식에_맞는_경우_참을_반환한다() {
        String input = "//a\\n1:2,3";
        String regex = "^//.\\\\n.*";

        Assertions.assertThat(input.matches(regex)).isTrue();
    }

    @Test
    void matches_커스텀_문자가_없는_경우_거짓을_반환한다() {
        String input = "//\\n1:2,3";
        String regex = "^//.\\\\n.*";

        Assertions.assertThat(input.matches(regex)).isFalse();
    }

    @Test
    void matches_커스텀_문자가_2자_이상인_경우_거짓을_반환한다() {
        String input = "//안녕\\n1:2,3";
        String regex = "^//.\\\\n.*";

        Assertions.assertThat(input.matches(regex)).isFalse();
    }

    @Test
    void matches_커스텀_문자_형식으로_시작하지_않으면_거짓을_반환한다() {
        String input = "1//a\\n1:2,3";
        String regex = "^//.\\\\n.*";

        Assertions.assertThat(input.matches(regex)).isFalse();
    }

}
