package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.Test;

public class ConverterTest extends NsTest {
    @Test
    void 문자열_정수_변환_테스트() {
        // given
        List<String> tokens = List.of("1", "2", "3");
        Converter converter = new Converter();

        // when
        List<Integer> result = converter.convertStringToInt(tokens);

        // then
        List<Integer> expected = List.of(1, 2, 3);
        assertThat(result).isEqualTo(expected);
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
