package calculator;

public class CalculatorController {

    private final CalculatorModel model;
    private final CalculatorView view;

    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {
        String userInput = view.getUserInput();

        // 공백 계열 입력이 들어왔을 경우 결과를 0으로 처리
        if (userInput.isBlank()) {
            userInput = "0";
        }

        // 커스텀 구분자 추가
        if (userInput.startsWith("//") && userInput.contains("\\n")) {
            userInput = model.setCustomDelimiter(userInput);
        }

        // 사용자 입력에서 숫자와 구분자를 분류한 뒤 결과 계산하기
        long sum = calculate(userInput);

        // 결과 출력 후 정상 종료
        view.showResult(sum);
        view.close();
    }

    private Long calculate(String userInput) {
        long sum = 0L;

        String regex = model.delimiterToRegex();
        String[] numbers = userInput.split(regex);
        for (String number : numbers) {
            sum += parseNumber(number);
        }

        return sum;
    }

    private Long parseNumber(String number) {
        long num;
        try {
            num = Long.parseLong(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("형식이 올바르지 않습니다.");
        }

        if (num < 0) {
            throw new IllegalArgumentException("양수를 입력해야 합니다.");
        }
        return num;
    }
}
