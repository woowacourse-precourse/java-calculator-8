package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Separator {
    /**
     * 입력 문자열에서 커스텀 구분자를 포함한 모든 구분자를 List<String>으로 반환합니다.
     * @param inputString 입력 문자열
     * @return 모든 구분자를 포함하는 List<String>
     */
    public List<String> getSeparator(String inputString) {
        List<String> separatorList = new ArrayList<>();

        // 기본 구분자 추가
        separatorList.add(",");
        separatorList.add(":");

        // 커스텀 구분자 추출
        String customSeparator = extractCustomSeparator(inputString);

        if (customSeparator != null) {
            separatorList.add(customSeparator);
        }

        return separatorList;
    }


    private String extractCustomSeparator(String inputString) {
        String tempInput = inputString;

        if (tempInput.startsWith("//")) {
            // '\\n' 문자열을 실제 줄 바꿈 문자 '\n'으로 변환하여 처리
            if (inputString.contains("\\n")) {
                tempInput = inputString.replace("\\n", "\n");
            }

            int newlineIndex = tempInput.indexOf('\n');

            // // (2자) 다음에 한 글자의 커스텀 구분자가 오고 바로 \n이 오는 경우 (예: //;\n)
            // newlineIndex > 2: 최소 "//;" (3자) 이상이어야 한다.
            // newlineIndex - 2 >= 1: 구분자 문자열의 길이가 최소 1자 이상이어야 한다.
            if (newlineIndex > 2 && (newlineIndex - 2 >= 1)) {
                String customParser = tempInput.substring(2, newlineIndex);

                // 커스텀 구분자는 한 글자
                if (customParser.length() == 1) {
                    return customParser;
                }
            }
        }

        // 커스텀 구분자를 찾지 못한 경우
        return null;
    }
}