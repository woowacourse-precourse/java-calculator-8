package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Separator {
    private static final String DEFAULT_REGEX = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_SUFFIX = "\n";

    public List<Integer> separate(String input) {
        // 빈 문자열 또는 null 예외 처리
        if (input == null || input.isEmpty()) {
            return List.of(); // 빈 리스트 반환
        }
        
        String numbersPart = input;
        String separator = DEFAULT_REGEX;

        // 커스텀 구분자 확인 및 분리
        if (input.startsWith(CUSTOM_PREFIX) && input.contains(CUSTOM_SUFFIX)) {
            int newlineIndex = input.indexOf(CUSTOM_SUFFIX);
            
            // "//"와 "\n" 사이에 구분자가 있는지 확인
            if (newlineIndex > CUSTOM_PREFIX.length()) {
                String customDelimiter = input.substring(CUSTOM_PREFIX.length(), newlineIndex);
                
                // 구분자가 정규표현식 특수문자일 경우를 대비해 Pattern.quote 사용
                separator = Pattern.quote(customDelimiter);
                
                // 숫자 부분만 추출
                numbersPart = input.substring(newlineIndex + 1);
            }
        }

        // 구분자를 기준으로 문자열 분리
        String[] numberStrings = numbersPart.split(separator);

        // 숫자 변환, 유효성 검증 및 List에 저장
        // "1,,2" 같은 경우 split하면 ["1", "", "2"]가 되므로, 빈 문자열은 무시해야 함
        List<Integer> numberList = new ArrayList<>();
        for (String numStr : numberStrings) {
            String trimmedStr = numStr.trim();
            if (trimmedStr.isEmpty()) {
                continue; // 빈 문자열은 무시
            }

            try {
                int number = Integer.parseInt(trimmedStr);
                
                // 음수 예외 처리
                if (number < 0) {
                    throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
                }
                numberList.add(number);
                
            } catch (NumberFormatException e) {
                // 숫자가 아닌 값 예외 처리
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: '" + trimmedStr + "'", e);
            }
        }

        return numberList;
    }
}