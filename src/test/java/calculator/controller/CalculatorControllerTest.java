package calculator.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import calculator.Controller.CalculatorController;
import calculator.service.CalculateService;
import calculator.view.ExceptionView;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.math.BigDecimal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorControllerTest {

    static class StubInputView extends InputView {
        private final String input;

        StubInputView(String input) {
            this.input = input;
        }

        @Override
        public String readInput() {
            return input;
        }
    }

    static class SpyOutputView extends OutputView {
        BigDecimal printed;

        @Override
        public void printResultOutput(BigDecimal result) {
            this.printed = result;
        }
    }

    static class SpyExceptionView extends ExceptionView {
        String printed;

        @Override
        public void printExceptionOutput(String message) {
            this.printed = message;
        }
    }

    static class FakeServiceSuccess extends CalculateService {
        private final BigDecimal toReturn;

        FakeServiceSuccess(BigDecimal toReturn) {
            this.toReturn = toReturn;
        }

        @Override
        public BigDecimal calculate(String raw) {
            return toReturn;
        }
    }

    static class FakeServiceThrowsIAE extends CalculateService {
        private final String msg;

        FakeServiceThrowsIAE(String msg) {
            this.msg = msg;
        }

        @Override
        public BigDecimal calculate(String raw) {
            throw new IllegalArgumentException(msg);
        }
    }

    static class FakeServiceThrowsRE extends CalculateService {
        @Override
        public BigDecimal calculate(String raw) {
            throw new RuntimeException("boom");
        }
    }

    @Test
    @DisplayName("정상 흐름: 입력을 받아 서비스 계산 후 출력한다")
    void run_success_printsResult() {
        StubInputView in = new StubInputView("1,2:3");
        SpyOutputView out = new SpyOutputView();
        SpyExceptionView err = new SpyExceptionView();
        CalculateService svc = new FakeServiceSuccess(new BigDecimal("6"));

        CalculatorController controller = new CalculatorController(in, out, err, svc);
        controller.run();

        assertEquals(new BigDecimal("6"), out.printed);
        assertNull(err.printed, "예외 출력이 없어야 함");
    }

    @Test
    @DisplayName("도메인 예외 발생 시 ExceptionView로 메시지를 출력한다")
    void run_illegalArgument_printsException() {
        StubInputView in = new StubInputView("bad");
        SpyOutputView out = new SpyOutputView();
        SpyExceptionView err = new SpyExceptionView();
        CalculateService svc = new FakeServiceThrowsIAE("잘못된 입력입니다.");

        CalculatorController controller = new CalculatorController(in, out, err, svc);
        controller.run();

        assertNull(out.printed, "결과 출력은 없어야 함");
        assertEquals("잘못된 입력입니다.", err.printed);
    }

    @Test
    @DisplayName("예기치 못한 런타임 예외는 일반 오류 메시지로 출력한다")
    void run_runtimeException_printsGenericMessage() {
        StubInputView in = new StubInputView("whatever");
        SpyOutputView out = new SpyOutputView();
        SpyExceptionView err = new SpyExceptionView();
        CalculateService svc = new FakeServiceThrowsRE();

        CalculatorController controller = new CalculatorController(in, out, err, svc);
        controller.run();

        assertNull(out.printed);
        assertEquals("알 수 없는 오류가 발생했습니다.", err.printed);
    }
}