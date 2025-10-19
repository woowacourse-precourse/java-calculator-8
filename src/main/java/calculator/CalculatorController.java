package calculator;

import java.util.List;

public class CalculatorController {

    private final CalculatorModel model;
    private final CalculatorView view;

    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {
        String userInput = view.getUserInput();
        List<String> delimiterList = model.getDelimiterList();

        // 커스텀 구분자 추가
        if (userInput.startsWith("//") && userInput.contains("\\n")) {
            userInput = setCustomDelimiter(userInput, delimiterList);
        }

        // 사용자 입력에서 숫자와 구분자를 분류한 뒤 결과 계산하기
        long sum = calculateFromUserInput(userInput, delimiterList);

        // 결과 출력 후 정상 종료
        view.showResult(sum);
        view.close();
    }

    private String setCustomDelimiter(String userInput, List<String> delimiterList) {
        // "\n" 위치 확인
        int index = userInput.indexOf("\\n");
        if (index == 2) {
            throw new IllegalArgumentException("커스텀 구분자가 존재하지 않습니다.");
        }

        // 문자 하나씩 구분자 리스트에 추가
        for (int i = 2; i < index; i++) {
            String newDelimiter = userInput.substring(i, i + 1);
            delimiterList.add(newDelimiter);
        }

        return userInput.substring(index + 2);
    }

    private Long calculateFromUserInput(String userInput, List<String> delimiterList) {
        long sum = 0L;

        String regex = delimiterListToRegex(delimiterList);
        String[] numbers = userInput.split(regex);
        for (String number : numbers) {
            sum += parseNumber(number);
        }

        return sum;
    }

    private String delimiterListToRegex(List<String> delimiterList) {
        String delimiters = String.join("", delimiterList);
        return "[" + delimiters + "]";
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
