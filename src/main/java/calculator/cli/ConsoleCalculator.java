package calculator.cli;

import calculator.application.AddUseCase;
import calculator.domain.StringCalculator;
import camp.nextstep.edu.missionutils.Console;

public class ConsoleCalculator {

    public void run() {
        try {
            System.out.println("덧셈할 문자열을 입력해 주세요.");
            String input = Console.readLine();

            AddUseCase useCase = new AddUseCase(new StringCalculator());
            int result = useCase.execute(input);

            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("잘못된 입력: " + e.getMessage());
        }
    }
}

