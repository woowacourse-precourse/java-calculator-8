package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringAddCalculatorTest {
	private StringAddCalculator calculator;

	@BeforeEach
	void setUp() {
		calculator = new StringAddCalculator();
	}

	@Test
	void 기본_구분자_쉼표() {
		assertThat(calculator.add("1,2,3")).isEqualTo(6);
	}

	@Test
	void 기본_구분자_콜론() {
		assertThat(calculator.add("1:2:3")).isEqualTo(6);
	}

	@Test
	void 기본_구분자_혼합() {
		assertThat(calculator.add("1,2:3")).isEqualTo(6);
	}

	@Test
	void 단일_커스텀_구분자() {
		assertThat(calculator.add("//;\\n1;2;3")).isEqualTo(6);
	}

	@Test
	void 커스텀_구분자_여러_문자() {
		assertThat(calculator.add("//;*\\n1;2*3")).isEqualTo(6);
	}

	@Test
	void 다중_커스텀_구분자_등록() {
		assertThat(calculator.add("//;\\n//q\\n1;2q3")).isEqualTo(6);
	}

	@Test
	void 커스텀_구분자와_기본_구분자_혼합() {
		assertThat(calculator.add("//;\\n1;2,3:4")).isEqualTo(10);
	}

	@Test
	void 빈_문자열() {
		assertThat(calculator.add("")).isEqualTo(0);
	}

	@Test
	void null_입력() {
		assertThat(calculator.add(null)).isEqualTo(0);
	}

	@Test
	void 공백_문자열() {
		assertThat(calculator.add("   ")).isEqualTo(0);
	}

	@Test
	void 구분자만_있는_경우() {
		assertThat(calculator.add(",,1,2")).isEqualTo(3);
	}

	@Test
	void 케이스1_슬래시가_나왔지만_줄바꿈이_끝까지_나오지_않음() {
		assertThatThrownBy(() -> calculator.add("//;"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessageContaining("커스텀 구분자 선언은 '\\n'으로 끝나야 합니다");
	}

	@Test
	void 케이스2_줄바꿈_다음에_숫자가_나옴() {
		assertThat(calculator.add("//;\\n1;2;3")).isEqualTo(6);
	}

	@Test
	void 케이스3_줄바꿈_다음에_슬래시가_나옴_추가_커스텀_구분자_등록() {
		assertThat(calculator.add("//;\\n//q\\n1;2q3")).isEqualTo(6);
	}

	@Test
	void 케이스4_줄바꿈_다음에_등록되지_않은_문자가_나옴() {
		assertThatThrownBy(() -> calculator.add("//;\\nq//q\\n1;2"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessageContaining("등록되지 않은 문자가 발견되었습니다");
	}

	@Test
	void 음수_입력시_예외() {
		assertThatThrownBy(() -> calculator.add("-1,2,3"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessageContaining("음수는 허용되지 않습니다");
	}

	@Test
	void 숫자가_아닌_문자_입력시_예외() {
		assertThatThrownBy(() -> calculator.add("1,a,3"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessageContaining("숫자 형식이 아닙니다");
	}

	@Test
	void 등록되지_않은_구분자_사용시_예외() {
		assertThatThrownBy(() -> calculator.add("1;2;3"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessageContaining("숫자 형식이 아닙니다");
	}
}