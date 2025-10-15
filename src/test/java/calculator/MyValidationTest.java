package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MyValidationTest {

  static MyValidation validation;
  static String[] tureStringArray, falseNegativeStringArray, falseInvalidInputStringArray;

  @BeforeEach
  void init() {
    validation = new MyValidation();
    tureStringArray = new String[]{"1", "2", "3", "4"};
    falseNegativeStringArray = new String[]{"-1", "2", "3", "4"};
    falseInvalidInputStringArray = new String[]{"1", "2", "f", "4"};
  }

  @Test
  @DisplayName("음수거나, 숫자가 아니면 IllegalArgumentException 예외를 내보낸다. ture 테스트")
  void validationAndReturnTrue() {
    List<Integer> integersList = validation.validationAndReturn(tureStringArray);
    assertThat(integersList).containsExactly(1, 2, 3, 4);
  }

  @Test
  @DisplayName("음수일 때 false 테스트")
  void validationAndReturnNegativeFalse() {
    assertThrows(IllegalArgumentException.class,
        () -> validation.validationAndReturn(falseNegativeStringArray));
  }

  @Test
  @DisplayName("숫자가 아닌 잘못된 입력일 때 false 테스트")
  void validationAndReturnInvalidInputFalse() {
    assertThrows(IllegalArgumentException.class,
        () -> validation.validationAndReturn(falseInvalidInputStringArray));
  }
}