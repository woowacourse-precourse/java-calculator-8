package service;

import java.util.ArrayList;
import java.util.List;

public class SentenceService {
    public List<Character> getCustomSeparators(String sentence) {
        List<Character> separators = new ArrayList<>();
        boolean isCustomSeparator = false;

        /* 입력문자열에서 커스텀 구분자 추출 */
        for (int i = 0; i < sentence.length(); i++) {
            if (i < sentence.length() - 1
                    && sentence.charAt(i) == '\\' && sentence.charAt(i + 1) == 'n') {
                isCustomSeparator = false;
            }

            if (isCustomSeparator) {
                separators.add(sentence.charAt(i));
            }

            if (i > 0
                    && sentence.charAt(i) == '/' && sentence.charAt(i - 1) == '/') {
                isCustomSeparator = true;
            }
        }
        return separators;
    }

    public List<Integer> getNumbers(String sentence, List<Character> separators) {
        List<Integer> numbers = new ArrayList<>();
        int pivot = 0;

        // 숫자 입력이 시작되는 인덱스 저장
        for (int i = 1; i < sentence.length(); i++) {
            if (sentence.charAt(i - 1) == '\\' && sentence.charAt(i) == 'n') {
                pivot = i + 1;
                break;
            }
        }

        // 입력 숫자 추출
        for (int i = pivot; i < sentence.length(); i++) {
            if (separators.contains(sentence.charAt(i))) {
                numbers.add(Integer.parseInt(sentence.substring(pivot, i)));
                pivot = i + 1;
            }
        }
        numbers.add(Integer.parseInt(sentence.substring(pivot)));
        return numbers;
    }
}
