package calculator.viewTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import calculator.view.InputView;

public class ReadInputTest {
    // 원래의 System.in을 백업
    private static final InputStream originalIn = System.in;

    private void setSystemIn(String input) {
        // 키보드 입력 대신 String을 읽도록 System.in을 교체
        System.setIn(new ByteArrayInputStream(input.getBytes()));
    }

    @AfterEach
    void restoreSystemIn() {
        // 테스트가 끝난 후 System.in을 원래대로 복구
        System.setIn(originalIn);
    }

    @DisplayName("입력 테스트")
    @Test
    void readInputTest() throws IOException {
        String mockInput = "1,2:3";
        
        // 테스트 실행 전에 System.in을 수정
        setSystemIn(mockInput); 

        InputView inputView = new InputView();
        String input = inputView.readInput();

        // InputView는 입력받은 "1,2:3"을 그대로 반환해야 함
        assertEquals(mockInput, input);
    }
}
