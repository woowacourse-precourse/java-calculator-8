package calculator.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.assertj.core.api.Assertions.*;

class OutputViewTest {

    @Test
    @DisplayName("결과 출력이 올바른 형식으로 표시된다")
    void printResultFormat() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        OutputView.printResult(6);

        assertThat(output.toString().trim()).isEqualTo("결과 : 6");
    }

    @Test
    @DisplayName("에러 메시지는 [ERROR] 형식으로 출력된다")
    void printErrorFormat() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        OutputView.printError("잘못된 입력입니다.");

        assertThat(output.toString().trim()).isEqualTo("[ERROR] 잘못된 입력입니다.");
    }
}
