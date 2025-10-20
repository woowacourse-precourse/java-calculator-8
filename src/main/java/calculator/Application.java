package calculator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Application {
    public static void main(String[] args) throws IOException {
        // TODO: 프로그램 구현
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = br.readLine();

        int result = StringCalculator.add(input);
        System.out.println("결과 : " + result);
    }
}
