package calculator.extractor;

import java.util.ArrayList;
import java.util.List;

public class CustomDelimiterExtractor {

    // \n 으로 분할된 문자열을 받아 커스텀 구분자를 List 형식으로 반환.
    public List<String> parseCustomDelimiter(String delimiter) {
        List<String> result = new ArrayList<>();
        for (int i = 2; i < delimiter.length(); i++) {
            result.add(String.valueOf(delimiter.charAt(i)));
        }
        return result;
    }

}
