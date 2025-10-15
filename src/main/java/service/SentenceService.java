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
}
