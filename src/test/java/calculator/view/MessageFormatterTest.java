package calculator.view;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class MessageFormatterTest {

    @Test
    void format_result_returns_korean_text_with_sum() {
        MessageFormatter view = new KoreanMessageFormatter();
        String text = view.formatResult(6);
        assertThat(text).isEqualTo("결과 : 6");
    }
}