package calculator.view;

import java.math.BigInteger;

public class Output {
    public void printResult(BigInteger result) {
        System.out.println("결과 : " + result);
    }

    public void printError(String message) {
        System.out.println("에러 : " + message);
    }
}
