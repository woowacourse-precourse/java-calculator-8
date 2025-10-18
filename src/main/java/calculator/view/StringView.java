package calculator.view;

import camp.nextstep.edu.missionutils.Console;

import java.sql.SQLOutput;

public class StringView {
    public String inputString() {
        System.out.println("덧셈할 문자열을 입력해주세요.");
        return Console.readLine();
    }

    public void printResult (int sum){
        System.out.println("결과 : " + sum);
    }
}