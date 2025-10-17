package calculator.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

/**
 * <h2>Input 테스트</h2>
 * Input 클래스의 정적 팩토리 메서드, 검증, 파싱 기능을 테스트합니다.
 *
 * @author Jaeik
 * @since 2025.10.15
 */
class InputTest {

    @Test
    @DisplayName("빈 문자열 검증 테스트")
    void 빈_문자열_검증_테스트() {
        // given
        Input input1 = Input.createDefaultInput("");
        Input input2 = Input.createDefaultInput(" ");

        // when & then
        assertThatCode(input1::validateInputPattern).doesNotThrowAnyException();
        assertThatCode(input2::validateInputPattern).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("기본 문자열 검증 테스트 - 성공")
    void 기본_문자열_검증_테스트_성공() {
        // given
        Input input1 = Input.createDefaultInput("1,2:3");
        Input input2 = Input.createDefaultInput("1.5,2.7:3.9");

        // when & then
        assertThatCode(input1::validateInputPattern).doesNotThrowAnyException();
        assertThatCode(input2::validateInputPattern).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("기본 문자열 검증 테스트 - 실패")
    void 기본_문자열_검증_테스트_실패() {
        // given
        Input input1 = Input.createDefaultInput("1,2;3");
        Input input2 = Input.createDefaultInput("1.5;2.7;3.9");

        // when & then
        assertThatCode(input1::validateInputPattern).
                isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력이 잘못 되었습니다");

        assertThatCode(input2::validateInputPattern).
                isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력이 잘못 되었습니다");
    }

    @Test
    @DisplayName("커스텀 문자열 검증 테스트 - 성공")
    void 커스텀_문자열_검증_테스트_성공() {
        // given
        Input input1 = Input.createCustomInput("1&2&3", "&");
        Input input2 = Input.createCustomInput("1.5#2.7#3.9", "#");

        // when & then
        assertThatCode(input1::validateInputPattern).doesNotThrowAnyException();
        assertThatCode(input2::validateInputPattern).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("커스텀 문자열 검증 테스트 - 실패")
    void 커스텀_문자열_검증_테스트_실패() {
        // given
        Input input1 = Input.createCustomInput("1&2:3", "&");
        Input input2 = Input.createCustomInput("1.5#2.7#3.9", ":");

        // when & then
        assertThatCode(input1::validateInputPattern).
                isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력이 잘못 되었습니다");

        assertThatCode(input2::validateInputPattern).
                isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력이 잘못 되었습니다");
    }

    @Test
    @DisplayName("잘못된 입력 패턴 검증 테스트 - 문자 포함")
    void 잘못된_입력_패턴_검증_테스트_문자_포함() {
        // given
        Input input = Input.createDefaultInput("1,a,3");

        // when & then
        assertThatThrownBy(input::validateInputPattern)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력이 잘못 되었습니다");
    }

    @Test
    @DisplayName("잘못된 입력 패턴 검증 테스트 - 음수 포함")
    void 잘못된_입력_패턴_검증_테스트_음수_포함() {
        // given
        Input input = Input.createDefaultInput("1,-2,3");

        // when & then
        assertThatThrownBy(input::validateInputPattern)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력이 잘못 되었습니다");
    }

    @Test
    @DisplayName("기본 구분자로 문자열 파싱 테스트")
    void 기본_구분자로_문자열_파싱_테스트() {
        // given
        Input input = Input.createDefaultInput("1,2.5:3");

        // when
        String[] result = input.parseStringInput();

        // then
        assertThat(result).containsExactly("1", "2.5", "3");
    }

    @Test
    @DisplayName("커스텀 구분자로 문자열 파싱 테스트")
    void 커스텀_구분자로_문자열_파싱_테스트() {
        // given
        Input input = Input.createCustomInput("1#2#3.7", "#");

        // when
        String[] result = input.parseStringInput();

        // then
        assertThat(result).containsExactly("1", "2", "3.7");
    }

    @Test
    @DisplayName("공백이 포함된 문자열 파싱 테스트")
    void 공백이_포함된_문자열_파싱_테스트() {
        // given
        Input input = Input.createDefaultInput("1, 2 : 3");

        // when
        String[] result = input.parseStringInput();

        // then
        assertThat(result).containsExactly("1", " 2 ", " 3");
    }

    @Test
    @DisplayName("빈 문자열 파싱 테스트")
    void 빈_문자열_파싱_테스트() {
        // given
        Input input = Input.createDefaultInput("");

        // when
        String[] result = input.parseStringInput();

        // then
        assertThat(result).containsExactly("");
    }
}