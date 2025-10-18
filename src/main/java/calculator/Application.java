package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        String input = ""; // TODO: 입력 받기

        List<String> defaultDelimiters = Arrays.asList(",", ":");
        List<String> customDelimiters = Util.extractCustomDelimiters(input);

        // 기본 구분자 + 커스텀 구분자 병합 후 중복 제거
        List<String> allDelimiters = new ArrayList<>(new LinkedHashSet<>(defaultDelimiters));
        allDelimiters.addAll(customDelimiters);
        allDelimiters = new ArrayList<>(new LinkedHashSet<>(allDelimiters));
        
        System.out.println(allDelimiters);

        // 입력 유효성 검사 (음수, 구분자 외 문자 등)
        Util.validateInput(input, allDelimiters);

        // TODO: 이후 allDelimiters를 사용해 분리/합산
    }

    /**
     * 입력 문자열 시작부에서 연속된 커스텀 구분자 헤더 라인들을 모두 읽어 추출한다.
     * 각 헤더 라인은 정확히 "//<문자>\n" 형식이어야 하며, <문자>는 1글자이다.
     * 커스텀 구분자 표기가 없으면 빈 리스트를 반환한다.
     */
    
}
