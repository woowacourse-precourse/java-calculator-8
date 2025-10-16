package calculator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private String input;
    private List<Integer> numbers = new ArrayList<>();
    private Delimiter delimiter

    private Calculator(String input) {
        this.input = input;
    }

    static Calculator on() throws IOException {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        return new Calculator(br.readLine());
    }

    void extractNumbers() {
        // TODO: 입력 문자열에서 구분자에 의해 숫자 추출
    }

    int calculate() {
        //TODO: numbers 합산하기
        return 0;
    }

}
