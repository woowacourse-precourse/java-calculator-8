package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.Test;

public class ParserTest extends NsTest {
    @Test
    void 기본_구분자_분리_테스트() {
        // given
        Parser parser = new Parser();
        String input = "1,2:3";

        // when
        List<String> result = parser.splitTokens(input);

        // then
        List<String> expected = List.of("1", "2", "3");
        assertThat(result).isEqualTo(expected);
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
