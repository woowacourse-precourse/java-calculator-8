package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculatorIntegrationTest {

  static StringSplitter stringSplitter;
  static MyValidation validation;
  static MyCalculator myCalculator;
  static String input;

  @Test
  @DisplayName("기본 구분자 통합 테스트")
  void calculatorIntegrationBasicTest() {
    input = "1,2;3,4;5,6";
    //1.구분자를 자른뒤에 String 배열로 반환한다.
    stringSplitter = new StringSplitter(input);
    String[] test = stringSplitter.stringSplitter();

    //2.정상적인 입력인지 검증한다.
    validation = new MyValidation();
    List<Integer> integerList = validation.validationAndReturn(test);

    //3.결과를 반환한다.
    myCalculator = new MyCalculator();
    int total = myCalculator.sum(integerList);
    assertThat(total).isEqualTo(21);
  }

  @Test
  @DisplayName("커스텀 구분자 통합 테스트")
  void calculatorIntegrationCustomTest() {
    input = "///re?a1\\n1/re?a12/re?a13/re?a14/re?a1";
    //1.구분자를 자른뒤에 String 배열로 반환한다.
    stringSplitter = new StringSplitter(input);
    String[] test = stringSplitter.stringSplitter();

    //2.정상적인 입력인지 검증한다.
    validation = new MyValidation();
    List<Integer> integerList = validation.validationAndReturn(test);

    //3.결과를 반환한다.
    myCalculator = new MyCalculator();
    int total = myCalculator.sum(integerList);
    assertThat(total).isEqualTo(10);
  }
}
