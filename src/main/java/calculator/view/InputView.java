package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public String readInput() {
//        첫번째 기능, “덧셈할 문자열을 입력해 주세요.” 출력
        System.out.println("덧셈할 문자열을 입력해주세요.");

//        두번째 기능, 사용자의 입력을 문자열로 받음.
//        조건으로는 MissionUtils 라이브러리 입력 메서드 사용
        String input = Console.readLine();

//        세번째 기능, 입력이 null 값을 입력할 경우,
//        IllegalArgumentException발생시키고 애플리케이션 종료한다.
        if (input == null || input.isEmpty()) {
            throw  new IllegalArgumentException("잘못된 값 입력");
        }

        return input;
    }
}
