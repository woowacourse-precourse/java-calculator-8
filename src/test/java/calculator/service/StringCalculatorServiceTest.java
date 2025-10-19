package calculator.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class StringCalculatorServiceTest {

    private static final double DELTA = 1e-9;

    private StringCalculatorService service;

    @BeforeEach
    void setUp() {
        service = new StringCalculatorService();
    }

    @Test
    void 입력이_비어있으면_0을_반환한다() {
        assertEquals(0, service.calculate(""), DELTA);
    }

    @Test
    void 기본_구분자만_있으면_0을_반환한다() {
        assertEquals(0, service.calculate(",,,:"), DELTA);
        assertEquals(0, service.calculate("::"), DELTA);
    }

    @Test
    void 기본_구분자로_구분된_숫자를_더한다() {
        assertEquals(6.0, service.calculate("1,2:3"), DELTA);
        assertEquals(6.0, service.calculate("1,2:3,"), DELTA);
    }

    @Test
    void 지정문만_있으면_0을_반환한다() {
        assertEquals(0, service.calculate("//;\\n"), DELTA);
        assertEquals(0, service.calculate("//;\\n;;;"), DELTA);
    }

    @Test
    void 지정문이_올바르지_않으면_예외를_던진다() {
        assertThrows(IllegalArgumentException.class,
                () -> service.calculate("//;2;,5,6"));
        assertThrows(IllegalArgumentException.class,
                () -> service.calculate(";\\n;;2;"));
    }

    @Test
    void 여러_커스텀_지정문은_지원하지_않는다() {
        assertThrows(IllegalArgumentException.class,
                () -> service.calculate("//;\\n//:\\n1;2:3"));
    }

    @Test
    void 구분자로_숫자를_더한다() {
        assertEquals(6, service.calculate("//;\\n1;2;3"), DELTA);
        assertEquals(6, service.calculate("//.\\n..2.3..1"), DELTA);
        assertEquals(6.2, service.calculate("//-\\n::2-3.2,,1"), DELTA);
        assertEquals(204, service.calculate("// \\n1 200 3"), DELTA);
    }

    @Test
    void 소수점_숫자를_더한다() {
        assertEquals(4, service.calculate("1.5,2.5"), DELTA);
        assertEquals(6.2, service.calculate("//-\\n::2-3.2,,1"), DELTA);
    }

    @Test
    void 음수_포함시_예외를_던진다() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> service.calculate("-1,2,3"));

        assertEquals("입력값이 올바르지 않습니다.", exception.getMessage());
    }

    @Test
    void 숫자가_아닌_토큰시_예외를_던진다() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> service.calculate("1,a,3"));

        assertEquals("입력값이 올바르지 않습니다.", exception.getMessage());
    }

    @Test
    void 큰_수를_더한다() {
        assertEquals(3_000_000_000_000.0, service.calculate("1000000000000,2000000000000"), 1e-6);
    }

    @Test
    void 지정문_없으면_원본을_반환한다() {
        Set<Character> delimiters = new HashSet<>(Set.of(':', ','));
        String input = "1,2:3";

        String result = service.extractCustomDelimiterAndStripDeclaration(input, delimiters);

        assertEquals(input, result);
    }

    @Test
    void 지정문_형식이_잘못되면_예외() {
        Set<Character> delimiters = new HashSet<>(Set.of(':', ','));
        assertThrows(IllegalArgumentException.class,
                () -> service.extractCustomDelimiterAndStripDeclaration("//;\\r1;2", delimiters));
    }

    @Test
    void 지정문을_제거하고_구분자를_등록한다() {
        Set<Character> delimiters = new HashSet<>(Set.of(':', ','));

        String stripped = service.extractCustomDelimiterAndStripDeclaration("//;\\n1;2;3", delimiters);

        assertEquals("1;2;3", stripped);
        assertTrue(delimiters.contains(';'));
        assertIterableEquals(List.of(1.0, 2.0, 3.0), service.tokenizeByDelimiter(stripped, delimiters));
    }

    @Test
    void 등록된_구분자로_숫자를_분리한다() {
        Set<Character> delimiters = new HashSet<>(Set.of(':', ','));
        assertIterableEquals(List.of(1.0, 2.0, 3.0), service.tokenizeByDelimiter("1,2:3", delimiters));
    }

    @Test
    void 문자열을_실수로_변환한다() {
        assertEquals(12.345, service.parseStringToDouble("12.345"), DELTA);
    }

    @Test
    void 문자열이_숫자가_아니면_예외를_던진다() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> service.parseStringToDouble("1a"));

        assertEquals("숫자가 아닌 값은 입력될 수 없습니다.", exception.getMessage());
    }

    @Test
    void 빈_리스트면_0을_반환한다() {
        assertEquals(0, service.calculateSum(List.of()), DELTA);
    }

    @Test
    void 숫자_리스트의_합을_계산한다() {
        assertEquals(6.5, service.calculateSum(List.of(1.0, 2.0, 3.5)), DELTA);
    }
}
