package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


// 기능 2 test 코드
public class StringCalculatorTest {
    private StringCalculator calculator;

    // 각 test 실행 전 StringCalculator 생성
    @BeforeEach
    void  setUp(){
        calculator = new StringCalculator();
    }

    @Test
    @DisplayName("null/빈 문자열: 0을 반환")
    void returnZero(){
        assertThat(calculator.add(null)).isEqualTo(0.0);
        assertThat(calculator.add("")).isEqualTo(0.0);
        assertThat(calculator.add("   ")).isEqualTo(0.0);
    }

    @Test
    @DisplayName("기본 구분자(쉼표, 콜론)로 분리된 숫자 합 반환")
    void sumNumber(){
        assertThat(calculator.add("1,2:3")).isEqualTo(6.0);
        assertThat(calculator.add("1.5,2.5")).isEqualTo(4.0);
    }


}
