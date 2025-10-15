package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

class StringAddCalculatorTest {

    @Test
    void 빈_문자열은_0을_반환한다() {
        assertThat(StringAddCalculator.add("")).isEqualTo(0);
    }

    @Test
    void 숫자_하나는_그대로_반환한다() {
        assertThat(StringAddCalculator.add("1")).isEqualTo(1);
    }

    @Test
    void 쉼표_구분자로_두_수를_더한다() {
        assertThat(StringAddCalculator.add("1,2")).isEqualTo(3);
    }

    @Test
    void 쉼표와_콜론_구분자로_세_수를_더한다() {
        assertThat(StringAddCalculator.add("1,2:3")).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_세미콜론을_사용한다() {
        String input = "//;\n1;2;3";
        assertThat(StringAddCalculator.add(input)).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_하나의_숫자() {
        String input = "//;\n1";
        assertThat(StringAddCalculator.add(input)).isEqualTo(1);
    }

    @Test
    void 음수는_예외를_발생시킨다() {
        assertThatThrownBy(() -> StringAddCalculator.add("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 커스텀_구분자_디버깅() {
        String input = "//;\n1";

        System.out.println("=== 입력 문자열 분석 ===");
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            System.out.printf("[%d] '%s' (ASCII: %d)%n",
                    i, c == '\n' ? "\\n" : String.valueOf(c), (int) c);
        }

        Pattern pattern = Pattern.compile("//(.)\n(.*)");
        Matcher m = pattern.matcher(input);
        System.out.println("매칭 결과: " + m.find());

        m.reset(); // 다시 매칭하기 위해 리셋
        if (m.find()) {
            System.out.println("그룹1 (구분자): " + m.group(1));
            System.out.println("그룹2 (본문): " + m.group(2));
        }

        int result = StringAddCalculator.add(input);
        assertThat(result).isEqualTo(1);
    }
}