package calculator;

import camp.nextstep.edu.missionutils.Console;

/**
 * Woowa-pre-course week 1.
 * Java-calculator-8.
 */
public class Application {
  /**
   * 프로그램의 메인 진입.
   */

  public static void main(String[] args) {
    System.out.println("덧셈할 문자열을 입력해 주세요.");
    String input = Console.readLine();
    try {
      ParseInput parser = new ParseInput(input);
      parser.run();
    } catch (Exception e) {
      throw new RuntimeException(e);
    }

    StringCalculator cal = new StringCalculator(input);
    int output = cal.run();
    System.out.println("결과 : " + input);

//    TestStringCalculator tester = new TestStringCalculator();
//    tester.run();
  }
}

