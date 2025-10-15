package calculator;

import calculator.mycalculator.MyCalculator;
import calculator.mycalculator.MyLongCalculator;
import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {

  public static void main(String[] args) {
    // TODO: 프로그램 구현
    StringSplitter stringSplitter = new StringSplitter();
    MyValidation validation = new MyValidation();
    MyCalculator<Long> calculator = new MyLongCalculator();

    //1. 입력 받기
    System.out.println("덧셈할 문자열을 입력해 주세요.");
    String input = Console.readLine();

    //2. 문자열 파싱
    String[] splitter = stringSplitter.stringSplitter(input);

    //3. 검증
    List<Long> validationAndReturn = validation.validationAndReturn(splitter);

    //4. 계산
    Long result = calculator.sum(validationAndReturn);

    //5. 출력
    System.out.println("결과 : " + result);
  }
}
