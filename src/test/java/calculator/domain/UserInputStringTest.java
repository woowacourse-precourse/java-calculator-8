package calculator.domain;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import model.domain.UserInputString;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class UserInputStringTest {

    @Test
    void 정상_문자열_기본구분자에서_예외없음() {
        assertDoesNotThrow(() -> new UserInputString("1,2:3.5"));
    }

    @Test
    void 커스텀_구분자_정상형식_세미콜론_예외없음() {
        assertDoesNotThrow(() -> new UserInputString("//;\\n1;2;3,4:5"));
    }

    @Test
    void null_입력이면_예외() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> new UserInputString(null));
        assertEquals("비어있는 문자열입니다.", ex.getMessage());
    }

    @Test
    void 허용되지_않는_문자_포함시_예외() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> new UserInputString("1,2@3"));
        assertEquals("허용되지 않는 문자입니다.", ex.getMessage());
    }

    @Test
    void 올바르지_않은_소수점_형식_예외() {
        IllegalArgumentException ex1 =
                assertThrows(IllegalArgumentException.class, () -> new UserInputString(".5"));
        assertEquals("올바른 소수점 형태를 사용해주세요.", ex1.getMessage());

        IllegalArgumentException ex2 =
                assertThrows(IllegalArgumentException.class, () -> new UserInputString("1."));
        assertEquals("올바른 소수점 형태를 사용해주세요.", ex2.getMessage());

        IllegalArgumentException ex3 =
                assertThrows(IllegalArgumentException.class, () -> new UserInputString("3.5.4"));
        assertEquals("올바른 소수점 형태를 사용해주세요.", ex3.getMessage());

        IllegalArgumentException ex4 =
                assertThrows(IllegalArgumentException.class, () -> new UserInputString("3..5"));
        assertEquals("올바른 소수점 형태를 사용해주세요.", ex4.getMessage());
    }

    @Test
    void 허용되지_않은_커스텀사용자_형식_예외() {
        // 커스텀 구분자 '.' 사용 -> 금지
        IllegalArgumentException ex1 =
                assertThrows(IllegalArgumentException.class, () -> new UserInputString("//.\\n1.23,23.4"));
        assertEquals("허용되지 않는 커스텀구분자 입니다.", ex1.getMessage());

        // 커스텀 구분자 숫자 사용 -> 금지
        IllegalArgumentException ex2 =
                assertThrows(IllegalArgumentException.class, () -> new UserInputString("//1\\n1,2:3"));
        assertEquals("허용되지 않는 커스텀구분자 입니다.", ex2.getMessage());

        // 커스텀 구분자 공백 사용 -> 금지
        IllegalArgumentException ex3 =
                assertThrows(IllegalArgumentException.class, () -> new UserInputString("// \\n1 2 3"));
        assertEquals("허용되지 않는 커스텀구분자 입니다.", ex3.getMessage());
    }

    @Test
    void 커스텀_구분자_형식을_지키지_않으면_세미콜론은_일반_문자라_예외() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> new UserInputString("/;\\n1;2;3"));
        assertEquals("허용되지 않는 문자입니다.", ex.getMessage());
    }

}