package calculator;

import java.util.ArrayList;
import java.util.List;

public class CalculatorModel {

    private final List<String> delimiterList = new ArrayList<>();

    public CalculatorModel() {
        delimiterList.add(",");
        delimiterList.add(":");
    }

    public List<String> getDelimiterList() {
        return delimiterList;
    }

    public String setCustomDelimiter(String userInput) {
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

    public String delimiterToRegex() {
        String delimiters = String.join("", delimiterList);
        return "[" + delimiters + "]";
    }
}
