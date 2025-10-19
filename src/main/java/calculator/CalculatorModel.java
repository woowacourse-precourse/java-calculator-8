package calculator;

import java.util.ArrayList;
import java.util.List;

public class CalculatorModel {

    private final List<String> delimiterList = new ArrayList<>();

    public CalculatorModel() {
        delimiterList.add(",");
        delimiterList.add(":");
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
            addDelimiterList(newDelimiter);
        }

        return userInput.substring(index + 2);
    }

    public String delimiterToRegex() {
        String delimiters = String.join("", delimiterList);
        return "[" + delimiters + "]";
    }

    private void addDelimiterList(String newDelimiter) {
        String escapeCharacters = "^-[]\\";

        // 정규 표현식 생성 시 다른 의미를 가질 수 있는 것들에 대해 이스케이프 처리
        if (escapeCharacters.contains(newDelimiter)) {
            delimiterList.add("\\" + newDelimiter);
        } else {
            delimiterList.add(newDelimiter);
        }
    }
}
