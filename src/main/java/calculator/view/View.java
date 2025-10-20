package calculator.view;


import camp.nextstep.edu.missionutils.Console;

public class View {

    public String inputNumbers() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        return Console.readLine();
    }

    public void outputView(int calculatedResult) {
        System.out.println("결과 : " + calculatedResult);
    }
}
