package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.math.BigInteger;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String line = Console.readLine();

        BigInteger result = StringSumCalculator.calculate(line);

        System.out.println("결과 : " + result);
    }
}
