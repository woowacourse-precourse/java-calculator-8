package calculator;

import camp.nextstep.edu.missionutils.Console;

/**
 * Woowa-pre-course week 1.
 * Java-calculator-8.
 */
public class Application {
  /** test_run. */
  public static Data run(String userInput) {
    try {
      Data inputData = new Data(userInput, ",:", null, 0);

      // 2. inputData -> parsing... -> parseData
      Data parseData = ParseInput.run(inputData);

      // 3. parseData -> calculating... -> return
      return StringCalculator.run(parseData);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
  public static void main(String[] args) {
    Tester tester = new Tester();
    tester.run();
  }

//  public static void main(String[] args) {
//    System.out.println("덧셈할 문자열을 입력해 주세요.");
//    try {
//      String userInput = Console.readLine();
//      Data resultData = Application.run(userInput);
//      System.out.println("결과 : " + resultData.result());
//    } catch (Exception e) {
//      e.printStackTrace();
//    }
//  }

  /** main. */
//  public static void main(String[] args) {
//    try {
//      System.out.println("덧셈할 문자열을 입력해 주세요.");
//
//      // 1. readline -> inputData
//      String userInput = Console.readLine();
//      Data inputData = new Data(userInput, ",:", null, 0);
//
//      // 2. inputData -> parsing... -> parseData
//      Data parseData = ParseInput.run(inputData);
//
//      // 3. parseData -> calculating... -> calData
//      Data calData = StringCalculator.run(parseData);
//      System.out.println("결과 : " + calData.result());
//    } catch (Exception e) {
//      throw new RuntimeException(e);
//    }
//  }
}
