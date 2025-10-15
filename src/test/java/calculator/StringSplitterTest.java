package calculator;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringSplitterTest {

  static StringSplitter basic, custom;

  @BeforeEach
  void init() {
    basic = new StringSplitter("1;2,3");
    custom = new StringSplitter("//?\\n1?2?3");
  }

  @Test
  @DisplayName("커스텀 구분자가 없으면 null, 있으면 커스텀 구분자가 나와야한다.")
  void findDelimiterTest() {
    String find = basic.findDelimiter();
    Assertions.assertThat(find).isEqualTo(null);
    String find2 = custom.findDelimiter();
    Assertions.assertThat(find2).isEqualTo("?");
  }

  @Test
  @DisplayName("커스텀 구분자가 없으면 , 와 ; 로 나누고, 커스텀 구분자가 있으면 그 구분자로 나눈다")
  void stringSplitter() {
    //기본 테스트
    String[] find = basic.stringSplitter();
    Assertions.assertThat(find).containsExactly("1", "2", "3");

    String[] find2 = custom.stringSplitter();
    Assertions.assertThat(find).containsExactly("1", "2", "3");
  }
}