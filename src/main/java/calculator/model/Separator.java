package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Separator {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String DEFAULT_DELIMITER = ",|;";

    public List<Integer> separate(String input) {
        // null 또는 빈 문자열 처리
        if (input == null || input.isEmpty()) {
            return List.of();
        }

        String delimiter = DEFAULT_DELIMITER;
        String numbersStr = input;

        // 커스텀 구분자 처리: //delimiter\nnumbers 형식
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            // \\n (백슬래시+n) 또는 \n (줄바꿈) 모두 처리
            int delimiterEndIndex = -1;
            
            // 먼저 실제 줄바꿈 문자 찾기
            delimiterEndIndex = input.indexOf('\n');
            
            // 줄바꿈이 없으면 \\n (백슬래시+n) 찾기
            if (delimiterEndIndex == -1) {
                delimiterEndIndex = input.indexOf("\\n");
                if (delimiterEndIndex != -1) {
                    delimiterEndIndex += 1; // \\n은 2글자이므로 조정
                }
            }

            if (delimiterEndIndex != -1) {
                delimiter = input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterEndIndex);
                
                if (delimiter.isEmpty()) {
                    throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
                }

                numbersStr = input.substring(delimiterEndIndex + 1);
                delimiter = Pattern.quote(delimiter);
            }
        }

        // 구분자로 분리
        String[] parts = numbersStr.split(delimiter);
        
        // 숫자로 변환 및 검증
        List<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            String trimmed = part.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            
            try {
                int num = Integer.parseInt(trimmed);
                validatePositive(num);
                numbers.add(num);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: '" + trimmed + "'", e);
            }
        }

        return numbers;
    }

    private void validatePositive(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
        }
    }
}