package calculator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ExtractorTest {
    @Test
    void feature2_success() {

        String input = "//;\\n";
        System.out.println("testInput = " + input);

        assertSimpleTest(
                () -> {
                    String extractedString = new Extractor().extract(input, input.length());
                    assertThat(extractedString).contains(";");
                }
        );
    }

    @Test
    void feature2_success_case2() {
        String input = "//;\\\n";
        assertSimpleTest(
                () -> {
                    String extractedString = new Extractor().extract(input, input.length());
                    assertThat(extractedString).contains(";\\");
                }
        );
    }

    @Test
    void feature2_success_case3() {
        String input = "/15613/;\\\\\\n1;2;3";
        assertSimpleTest(
                () -> {
                    String extractedString = new Extractor().extract(input, input.length());
                    assertThat(extractedString).contains("/15613/;\\\\1;2;3");
                }
        );
    }
}