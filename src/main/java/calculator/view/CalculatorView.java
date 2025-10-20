package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class CalculatorView { // camp.nextstep.edu.missionutils.Console 이걸 바탕으로 작성
    // 데이터 입력
    public String inputData() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        if (input == null || input.trim().isEmpty() && !input.isEmpty()) {
            throw new IllegalArgumentException("입력값이 없습니다.");
        }

        return input;
    }

    // 데이터 출력
    public void outputData(int result) {
        System.out.println("결과 : " + result);
    }

    // 스트림 닫기
    public void close() { // 테스트코드를 사용하기 때문에 지금은 필요없지만 실제 환경에서 할때는 필요하기에 우선 주석 처리 함
        Console.close();
    }
}
