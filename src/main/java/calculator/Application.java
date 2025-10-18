package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        String input = Console.readLine();
        System.out.println(input);
        List<String> defaultDelimiters = Arrays.asList(",", ":");
        List<String> customDelimiters = Util.extractCustomDelimiters(input);

        // 기본 구분자 + 커스텀 구분자 병합 후 중복 제거
        List<String> allDelimiters = new ArrayList<>(new LinkedHashSet<>(defaultDelimiters));
        allDelimiters.addAll(customDelimiters);
        allDelimiters = new ArrayList<>(new LinkedHashSet<>(allDelimiters));
        
        // 숫자 리스트 파싱 및 합산
        List<Integer> numbers = Util.parseNumbers(input, allDelimiters);
        int sum = 0;
        for (Integer n : numbers) {
            sum += n;
        }
        System.out.println("결과 : " + sum);
    }

    /**
     * 입력 문자열 시작부에서 연속된 커스텀 구분자 헤더 라인들을 모두 읽어 추출한다.
     * 각 헤더 라인은 정확히 "//<문자>\n" 형식이어야 하며, <문자>는 1글자이다.
     * 커스텀 구분자 표기가 없으면 빈 리스트를 반환한다.
     */
    
}
