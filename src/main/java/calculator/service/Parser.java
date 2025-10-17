package calculator.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Parser {
    private final List<Character> defaultSeparators = Arrays.asList(',', ':');

    private char getCustomSeparator(String data) {
        if (data.startsWith("//")) {
            if (data.indexOf("\\n") != 3) {
                throw new IllegalArgumentException("커스텀 구분자 입력 형식이 정상적이지 않습니다.");
            }
            return data.charAt(2);
        }

        return ',';
    }

    private List<String> separate(String data, int startIndex, List<Character> separators) {
        List<String> result = new ArrayList<>();
        int startNum = startIndex;
        for (int i = startIndex; i < data.length(); i++) {
            if (separators.contains(data.charAt(i))) {
                result.add(data.substring(startNum, i));
                startNum = i + 1;
            }
        }
        if (startNum < data.length()) {
            result.add(data.substring(startNum));
        }
        return result;
    }

    public List<Double> parseString(String data) {
        Character customSeparator = getCustomSeparator(data);
        List<Character> currSeparator = new ArrayList<>(defaultSeparators);

        int startIndex = 0;
        if (customSeparator != ',') {
            currSeparator.add(customSeparator);
            startIndex = 5;
        }

        List<String> separatedData = separate(data, startIndex, currSeparator);
        List<Double> result = new ArrayList<>();
        for (String item: separatedData) {
            try {
                double itemValue = Double.parseDouble(item);
                if (itemValue < 0) {
                    throw new IllegalArgumentException("숫자가 음수일 수 없습니다.");
                }
                result.add(itemValue);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("double 형식이 아닙니다: " + item);
            }
        }

        return result;
    }
}
